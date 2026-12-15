// Ask for confirmation before deleting an employee.
document.addEventListener('DOMContentLoaded', function () {
  document.querySelectorAll('.delete-form').forEach(function (form) {
    form.addEventListener('submit', function (e) {
      var name = form.getAttribute('data-name');
      if (!confirm('Are you sure you want to delete "' + name + '"? This cannot be undone.')) {
        e.preventDefault();
      }
    });
  });
});
