### Admin

#### get all users

```bash
curl -X GET --location "http://localhost:8080/topjava/rest/admin/users"
```

#### get user
```bash
curl -X GET --location "http://localhost:8080/topjava/rest/admin/users/100001"
```

#### create
```bash
curl -X POST --location "http://localhost:8080/topjava/rest/admin/users" \
    -H "Content-Type: application/json" \
    -d '{
          "email": "test_curl@test.com",
          "password": "test_curl",
          "enabled": true,
          "registered": "2024-04-03T10:15",
          "roles": [],
          "caloriesPerDay": 2000,
          "meals": [],
          "name": "Test Curl"
        }'
```
#### delete
```bash
curl -X DELETE --location "http://localhost:8080/topjava/rest/admin/users/100000"
```

#### update
```bash
curl -X PUT --location "http://localhost:8080/topjava/rest/admin/users/100000" \
    -H "Content-Type: application/json" \
    -d '{
          "email": "updated_curl@test.com",
          "password": "updated_curl",
          "enabled": true,
          "roles": [],
          "caloriesPerDay": 2000,
          "name": "Updated Name"
        }'
```

#### get by email
```bash
curl -X GET --location "http://localhost:8080/topjava/rest/admin/users/by-email?email=user%40yandex.ru"
```

#### get with meals
```bash
curl -X GET --location "http://localhost:8080/topjava/rest/admin/users/100000/with-meals"
```

### User

#### get profile
```bash
curl -X GET --location "http://localhost:8080/topjava/rest/profile/"
```

#### get profile with meals
```bash
curl -X GET --location "http://localhost:8080/topjava/rest/profile/100000/with-meals"
```

#### delete
```bash
curl -X DELETE --location "http://localhost:8080/topjava/rest/profile/"
```

#### update
```bash
curl -X PUT --location "http://localhost:8080/topjava/rest/profile/" \
    -H "Content-Type: application/json" \
    -d '{
          "email": "update_curl@test.com",
          "password": "update_curl",
          "enabled": true,
          "roles": [],
          "caloriesPerDay": 2000,
          "name": "Updated Name"
        }'
```

### Meal
#### meals (jsp)
```bash
curl -X GET --location "http://localhost:8080/topjava/meals"
```
#### users (jsp)
```bash
curl -X GET --location "http://localhost:8080/topjava/users"
```

### rest get meals
```bash
curl -X GET --location "http://localhost:8080/topjava/rest/meals"
```

### rest get meal
```bash
curl -X GET --location "http://localhost:8080/topjava/rest/meals/100003"
```

### rest delete meal
```bash
curl -X DELETE --location "http://localhost:8080/topjava/rest/meals/100003"
```

### rest create meal
```bash
curl -X POST --location "http://localhost:8080/topjava/rest/meals" \
    -H "Content-Type: application/json" \
    -d '{
          "dateTime": "2024-04-03T10:15",
          "description": "Curl meal",
          "calories": 3000
        }'
```

### rest update meal
```bash
curl -X PUT --location "http://localhost:8080/topjava/rest/meals/100003" \
    -H "Content-Type: application/json" \
    -d '{
          "dateTime": "2024-04-03T10:15",
          "description": "Curl meal updated",
          "calories": 1000
        }'
```

### rest get between meals
```bash
curl -X GET --location "http://localhost:8080/topjava/rest/meals/filter?startDate=2020-01-30&startTime=08%3A00&endDate=2020-01-30&endTime=15%3A00"
```








