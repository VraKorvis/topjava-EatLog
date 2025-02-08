<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<html lang="ru">
<head>
    <style>
        .green {
            background-color: green;
        }

        .red {
            background-color: red;
        }
    </style>
    <title>Users</title>
</head>
<body>
<h3><a href="index.html">Home</a></h3>
<hr>
<h2>Meals</h2>
<table border="1">
    <thead>
    <tr>
        <th>Description</th>
        <th>Calories</th>
        <th>Date</th>
    </tr>
    </thead>
    <tbody>
    <jsp:useBean id="mealsTo" scope="request" type="java.util.List"/>
    <c:forEach items="${mealsTo}" var="meal">
        <tr style="background-color:${meal.isExcess() ? 'red' : 'greenyellow'}">
            <td>${meal.getDescription()}</td>
            <td>${meal.getCalories()}</td>
            <td>${fn:replace(meal.getDateTime(), 'T', ' ')}</td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>