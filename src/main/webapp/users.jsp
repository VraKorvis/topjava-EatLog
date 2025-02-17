<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html lang="ru">
<head>
    <title>Users</title>
    <style>
        .normal {
            color: black;
        }

    </style>
</head>
<body>

<section>
    <h3><a href="index.html">Home</a></h3>
    <hr>
    <h2>Users</h2>
    <table border="1" cellpadding="8" cellspacing="0">
        <thead>
        <tr>
            <th>Date</th>
            <th>Description</th>
            <th>Calories</th>
            <th></th>
            <th></th>
        </tr>
        </thead>
        <c:forEach items="${requestScope.users}" var="user">
            <jsp:useBean id="user" type="ru.javawebinar.topjava.model.User"/>
            <tr class='normal'>
                <td>${user.id}</td>
                <td>${user.name}</td>
                <td>${user.email}</td>
                <td>${user.caloriesPerDay}</td>
                <td>${user.registered}</td>
                <td>${user.roles}</td>
            </tr>
        </c:forEach>
    </table>
</section>
</body>
</html>