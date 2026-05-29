function confirmDelete() {
    if (confirm("Bạn có muốn xóa giao dịch này không?")) {
        document.getElementById('deleteForm').submit();
    } else {
        window.location.href = '/transactions';
    }
}
