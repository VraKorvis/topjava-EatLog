const mealsAjaxUrl = "profile/meals/";

// https://stackoverflow.com/a/5064235/548473
const ctx = {
    ajaxUrl: mealsAjaxUrl,
    updateTable: filterTable,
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
            ]
        })
    );
    styleExcessRows();
});

function filterTable() {
    const formData = $("#filter-form").serialize();
    $.ajax({
            url: ctx.ajaxUrl + "filter",
            data: formData,
            method: "GET",
        }
    ).done(updateTableByData);
}

function styleExcessRows() {
    ctx.datatableApi.rows().every(function () {
        const data = this.data();
        const row = this.node();
        $(row).attr("data-meal-excess", data.excess);
    });
}

function edit(meal) {
    $("#id").val(meal.id);
    $("#dateTime").val(meal.dateTime.substring(0, 16));
    $("#description").val(meal.description);
    $("#calories").val(meal.calories);
    $("#editRow").modal("show");
}

function resetFilter() {
    const form = document.getElementById("filter-form");
    form.reset();
    window.location.href = form.action;
}
