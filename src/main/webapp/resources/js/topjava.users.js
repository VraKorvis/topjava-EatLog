const userAjaxUrl = "admin/users/";

// https://stackoverflow.com/a/5064235/548473
const ctx = {
    ajaxUrl: userAjaxUrl,
    updateTable: function () {
        $.get(ctx.ajaxUrl, updateTableByData);
    }
};

// $(document).ready(function () {
$(function () {
    makeEditable(
        $("#datatable").DataTable({
            "paging": false,
            "info": true,
            "columns": [
                {
                    "data": "name"
                },
                {
                    "data": "email"
                },
                {
                    "data": "roles"
                },
                {
                    "data": "enabled"
                },
                {
                    "data": "registered"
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
                    "asc"
                ]
            ]
        })
    );
});

function changeEnable(checkbox, id){
    const isEnable = checkbox.checked;

    $.ajax({
        url: ctx.ajaxUrl + id,
        method: 'PATCH',
        contentType: 'application/json',
        data: JSON.stringify({
            enable: isEnable
        }),
    }).done(function () {
        ctx.updateTable();
        updateEnable(checkbox);
        successNoty("status updated");
    });
}

function updateEnable(checkbox) {
    const isEnable = checkbox.checked;
    const userRow = checkbox.closest('tr');
    if (isEnable) {
        userRow.removeClass('table-secondary').addClass('table-primary');
    } else {
        userRow.removeClass('table-primary').addClass('table-secondary');
    }
}