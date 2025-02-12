<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ page contentType="text/html;charset=UTF-8" %>

<html lang="ru">
<head>
    <style>
        .green {
            color: green;
        }

        .red {
            color: red;
        }
    </style>
    <title>Users</title>
</head>
<body>
<h3><a href="index.html">Home</a></h3>
<hr>
<h2>Meals</h2>
<p><a href="meals?action=insert">Add User</a></p>
<table border="1">
    <thead>
    <tr>
        <th>Description</th>
        <th>Calories</th>
        <th>Date</th>
        <th></th>
        <th></th>
    </tr>
    </thead>
    <tbody>
    <jsp:useBean id="meals" scope="request" type="java.util.List"/>
    <c:forEach items="${meals}" var="meal">
        <tr class="${meal.isExcess() ? 'red' : 'green'}">
            <td>${meal.getDescription()}</td>
            <td>${meal.getCalories()}</td>
            <td>${fn:replace(meal.getDateTime(), 'T', ' ')}</td>
            <td><a href="meals?action=edit&id=${meal.getId()}">Edit</a></td>
            <td><a href="meals?action=delete&id=${meal.getId()}">Delete</a></td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>