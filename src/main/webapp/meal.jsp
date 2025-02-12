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
        <input type="datetime-local" name="date" id="date" name="dateInput" value="${meal.getDateTime()}">
    </label>
    <p>Description:</p>
    <label>
        <textarea name="description" id="description" rows="3" cols="40"><c:out value='${meal.getDescription()}'/></textarea>
    </label>
    <p>Calories:</p>
    <label>
        <input type="number" name="calories" min="0" step="1" value="${meal.getCalories()}">
    </label>
    <button type="submit" id="btnSave" value="Save">Save</button>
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

    document.getElementById("btnSave").disabled = true; // Изначально кнопка отключена
    function validateForm() {
        // Получаем все поля ввода
        const inputs = document.querySelectorAll('input');
        // Проверяем, что все поля заполнены
        for (let i = 0; i < inputs.length; i++) {
            if (!inputs[i].value) { // Если поле пустое
                document.getElementById("btnSave").disabled = true; // отключаем кнопку
                return; // Возвращаем, кнопка остаётся отключённой
            }
        }
        document.getElementById("btnSave").disabled = false; // Кнопка активируется, если все поля заполнены
    }
    // Добавляем обработчики событий к textarea (тк это не поле input)
    document.querySelector('#description').addEventListener('input', function() {
        validateForm();
    });
    // Добавляем обработчики событий ко всем полям ввода
    const inputs = document.querySelectorAll('input');
    for (let i = 0; i < inputs.length; i++) {
        inputs[i].addEventListener('input', function() { // input - событие ввода
            validateForm();
        });
        inputs[i].addEventListener('keyup', function() { // keyup - событие отпускание клавиши
            validateForm();
        });
    }
    validateForm();
</script>

</body>
</html>
