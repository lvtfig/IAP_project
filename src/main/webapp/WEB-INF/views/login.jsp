<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Logowanie</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <h2 class="mb-4">Zaloguj się</h2>

    <c:if test="${param.error == 'true'}">
        <div class="alert alert-danger">Nieprawidłowy e-mail lub hasło.</div>
    </c:if>

    <c:if test="${param.logout == 'true'}">
        <div class="alert alert-success">Zostałeś wylogowany.</div>
    </c:if>

    <c:if test="${param.expired == 'true'}">
        <div class="alert alert-warning">Twoja sesja wygasła. Zaloguj się ponownie.</div>
    </c:if>

    <form action="/login" method="post" class="needs-validation">
        <div class="mb-3">
            <label for="username" class="form-label">E-mail</label>
            <input type="text" name="username" id="username" class="form-control" required />
        </div>
        <div class="mb-3">
            <label for="password" class="form-label">Hasło</label>
            <input type="password" name="password" id="password" class="form-control" required />
        </div>
        <button type="submit" class="btn btn-primary">Zaloguj się</button>
    </form>

    <div class="mt-3">
        <p>Nie masz konta? <a href="/register">Zarejestruj się</a></p>
    </div>
</div>
</body>
</html>