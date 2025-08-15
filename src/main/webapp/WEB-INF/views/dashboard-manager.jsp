<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Dashboard</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <h2>Witaj na swoim dashboardzie!</h2>
    <p>Zalogowany jako: <strong>${email}</strong></p>

    <div class="mt-4">
        <a href="/all-reservations" class="btn btn-outline-primary">Wszystkie rezerwacje</a>
        <a href="/client-list" class="btn btn-outline-secondary">Lista klientów</a>
        <a href="/logout" class="btn btn-outline-danger">Wyloguj się</a>
    </div>

    <div class="mt-4">
        <p>Więcej opcji będzie widocznych w zależności od Twojej roli.</p>
    </div>
</div>
</body>
</html>