const mealsAjaxUrl = "profile/meals/";

// https://stackoverflow.com/a/5064235/548473
const ctx = {
    ajaxUrl: mealsAjaxUrl,
};

// $(document).ready(function () {
$(function () {
    makeEditable(
        $("#datatable").DataTable({
            "paging": false,
            "info": true,
            "columns": [
                {
                    "data": "dateTime"
                },
                {
                    "data": "description"
                },
                {
                    "data": "calories"
                },
                {
                    "defaultContent": "Edit",
                    "orderable": false
                },
                {
                    "defaultContent": "Delete",
                    "orderable": false
                }
            ],
            "order": [
                [
                    0,
                    "desc"
                ]
            ],
            // "ajax": {
            //     "url": ctx.ajaxUrl, // Убедись, что это правильный путь
            //     "dataSrc": "" // Пустой путь, если возвращается массив объектов
            // }
        })
    );
    styleExcessRows();
});

function filterTable() {
    const formData = $("#filter-form").serialize(); // собираем данные из формы
    $.get(ctx.ajaxUrl + "filter", formData, function (data) {
        ctx.datatableApi.clear().rows.add(data).draw(); // обновляем таблицу
    })
    styleExcessRows();
}

// function styleExcessRows() {
//     $("tr[data-meal-excess]").each(function () {
//         const isExcess = $(this).data("meal-excess");
//         if (isExcess) {
//             $(this).addClass("text-danger"); // красный текст
//             // или например $(this).addClass("table-danger"); // красный фон
//         } else {
//             $(this).removeClass("text-danger table-danger");
//         }
//     });
// }

function styleExcessRows() {
    ctx.datatableApi.rows().every(function () {
        const data = this.data();
        const row = this.node();
        $(row).attr("data-meal-excess", data.excess);
    });
}

function edit(meal) {
    $("#id").val(meal.id); // Установка id
    $("#dateTime").val(meal.dateTime.substring(0, 16));
    $("#description").val(meal.description);
    $("#calories").val(meal.calories);

    $("#editRow").modal("show");
}
