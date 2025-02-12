<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<html lang="ru">
<head>
    <title>Meal</title>
</head>
<body>
<h3><a href="index.html">Home</a></h3>
<hr>
<h1>Edit Meal</h1>
<form action="meals" method="post" name="frmAddMeal">
    <p>Date:</p>
    <label>
        <input type="datetime-local" id="date1" name="dateInput" value="${meal.getDateTime()}">
    </label>
    <p>Description:</p>
    <label>
        <textarea name="description" rows="3" cols="40"><c:out value='${meal.getDescription()}'/></textarea>
    </label>
    <p>Calories:</p>
    <label>
        <input type="number" name="calories" min="0" step="1" value="${meal.getCalories()}">
    </label>
    <button type="submit" value="Save">Save</button>
    <button onclick="window.history.back()" type="button">Cancel</button>
</form>

<script>
    // Устанавливаем текущее время в случае, если поле пустое
    window.onload = function() {
        const dateInput = document.getElementById('date');
        if (!dateInput.value) {
            const now = new Date();
            const datetimeLocal = now.toISOString().slice(0, 16);
            dateInput.value = datetimeLocal;
        }
    }
</script>

</body>
</html>
