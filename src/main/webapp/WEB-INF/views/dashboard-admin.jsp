<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Dashboard Admin</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <h2>Witaj na swoim dashboardzie!</h2>
    <p>Zalogowany jako: <strong>${fullUserInfo}</strong></p>

    <div class="mt-4">
        <!-- Funkcje dostępne dla użytkowników -->
        <a href="/my-reservations" class="btn btn-outline-primary me-2">Moje rezerwacje</a>
        <a href="/offer" class="btn btn-outline-secondary me-2">Lista pojazdów</a>

        <!-- Funkcje dostępne dla managera/admina -->
        <a href="/all-reservations" class="btn btn-outline-success me-2">Wszystkie rezerwacje</a>
        <a href="/client-list" class="btn btn-outline-info me-2">Lista klientów</a>

        <!-- Wylogowanie -->
        <a href="/logout" class="btn btn-outline-danger">Wyloguj się</a>
    </div>

    <div class="mt-4">
        <p>Jako administrator masz dostęp do wszystkich funkcji systemu.</p>
    </div>
</div>
</body>
</html>