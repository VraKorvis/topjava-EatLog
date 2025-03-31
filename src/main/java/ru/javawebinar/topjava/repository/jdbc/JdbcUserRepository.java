package ru.javawebinar.topjava.repository.jdbc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.support.DataAccessUtils;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.DefaultTransactionDefinition;
import org.springframework.util.StringUtils;
import ru.javawebinar.topjava.model.Role;
import ru.javawebinar.topjava.model.User;
import ru.javawebinar.topjava.repository.UserRepository;

import javax.sql.DataSource;
import java.util.*;
import java.util.stream.Collectors;

import static ru.javawebinar.topjava.util.ValidationUtil.validate;

@Repository
@Transactional(readOnly = true)
public class JdbcUserRepository implements UserRepository {
    private static final Logger log = LoggerFactory.getLogger(JdbcUserRepository.class);

    private static final BeanPropertyRowMapper<User> ROW_MAPPER = BeanPropertyRowMapper.newInstance(User.class);

    private final JdbcTemplate jdbcTemplate;

    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    private final SimpleJdbcInsert insertUser;

    private final DataSourceTransactionManager transactionManager;
    private final DataSource dataSource;

    @Autowired
    public JdbcUserRepository(JdbcTemplate jdbcTemplate, NamedParameterJdbcTemplate namedParameterJdbcTemplate, DataSource dataSource) {
        this.insertUser = new SimpleJdbcInsert(jdbcTemplate)
                .withTableName("users")
                .usingGeneratedKeyColumns("id");

        this.jdbcTemplate = jdbcTemplate;
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;

        this.dataSource = dataSource;
        transactionManager = new DataSourceTransactionManager(dataSource);
    }

    @Override
    public User save(User user) {
        DefaultTransactionDefinition def = new DefaultTransactionDefinition();
        TransactionStatus status = transactionManager.getTransaction(def);
        BeanPropertySqlParameterSource parameterSource = new BeanPropertySqlParameterSource(user);

        try {
            if (user.isNew()) {
                Number newKey = insertUser.executeAndReturnKey(parameterSource);
                user.setId(newKey.intValue());
                List<Object[]> batchArgs = new ArrayList<>();
                for (Role role : user.getRoles()) {
                    batchArgs.add(new Object[]{user.getId(), role.name()});
                }
                if (!batchArgs.isEmpty()) {
                    jdbcTemplate.batchUpdate(
                            "INSERT INTO user_role (user_id, role) VALUES (?, ?)",
                            batchArgs
                    );
                }
                validate(user);
                transactionManager.commit(status);
            } else {
                int results = namedParameterJdbcTemplate.update("UPDATE users SET name=:name, email=:email, password=:password, registered=:registered, enabled=:enabled, calories_per_day=:caloriesPerDay WHERE id=:id", parameterSource);
                if (results == 0) {
                    return null;
                }

                jdbcTemplate.update("DELETE FROM user_role WHERE user_id = ?", user.getId());

                String insertRolesSql = "INSERT INTO user_role (user_id, role) VALUES (?, ?)";
                List<Object[]> batchArgs = new ArrayList<>();
                for (Role role : user.getRoles()) {
                    batchArgs.add(new Object[]{user.getId(), role.name()});
                }
                jdbcTemplate.batchUpdate(insertRolesSql, batchArgs);
                validate(user);
                transactionManager.commit(status);
                return user;
            }
        } catch (Exception e) {
            log.info("TransactionStatus: {}", status);
            transactionManager.rollback(status);
            throw e;
        }

        return user;
    }

    @Override
    public boolean delete(int id) {
        return jdbcTemplate.update("DELETE FROM users WHERE id=?", id) != 0;
    }

    @Override
    public User get(int id) {
        List<User> users = jdbcTemplate.query(
                "SELECT * FROM users WHERE id=?",
                ROW_MAPPER,
                id
        );

        if (!users.isEmpty()) {
            User user = users.getFirst();
            List<Role> roles = jdbcTemplate.queryForList("SELECT role FROM user_role WHERE user_id=?", Role.class, user.getId());
            user.setRoles(roles);
        }

        return DataAccessUtils.singleResult(users);
    }

    @Override
    public User getByEmail(String email) {
//        return jdbcTemplate.queryForObject("SELECT * FROM users WHERE email=?", ROW_MAPPER, email);
//        List<User> users = jdbcTemplate.query("SELECT * FROM users r WHERE email=?", ROW_MAPPER, email);
        List<User> users = jdbcTemplate.query(
                "SELECT * FROM users WHERE email=?",
                ROW_MAPPER,
                email
        );

        if (!users.isEmpty()) {
            User user = users.getFirst();
            List<Role> roles = jdbcTemplate.queryForList("SELECT role FROM user_role WHERE user_id=?", Role.class, user.getId());
            user.setRoles(roles);
        }
        return DataAccessUtils.singleResult(users);
    }

    @Override
    public List<User> getAll() {
        return jdbcTemplate.query(
                "SELECT * FROM users LEFT JOIN user_role r ON users.id = r.user_id ",
                (ResultSetExtractor<List<User>>) rs -> {
                    Map<Integer, User> userMap = new HashMap<>();

                    while (rs.next()) {
                        Integer userId = rs.getInt("id");
                        if (!userMap.containsKey(userId)) {
                            User user = new User();
                            user.setId(userId);
                            user.setName(rs.getString("name"));
                            user.setEmail(rs.getString("email"));
                            user.setPassword(rs.getString("password"));
                            user.setEnabled(rs.getBoolean("enabled"));
                            user.setCaloriesPerDay(rs.getInt("calories_per_day"));
                            user.setRegistered(rs.getTimestamp("registered"));
                            userMap.put(userId, user);
                        }

                        User user = userMap.get(userId);
                        String roleName = rs.getString("role");
                        if (StringUtils.hasLength(roleName)) {
                            Role role = Role.valueOf(rs.getString("role"));
                            user.getRoles().add(role);
                        }
                    }

                    return userMap.values().stream()
                            .sorted(Comparator.comparing(User::getName)
                                    .thenComparing(User::getEmail))
                            .collect(Collectors.toList());
                }
        );
    }



}
