<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Odmowa dostępu</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <h2 class="text-danger">Odmowa dostępu</h2>
    <p>Nie masz uprawnień do przeglądania tej zawartości.</p>
    <a href="${pageContext.request.contextPath}/redirect-dashboard" class="btn btn-outline-primary">Powrót do panelu</a>
</div>
</body>
</html>