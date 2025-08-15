<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Lista użytkowników</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"/>
</head>
<body class="p-4">
<div class="container">
    <h2 class="mb-4">Lista użytkowników</h2>

    <h3 class="mt-4">ADMIN</h3>
    <table class="table table-bordered mt-2">
        <thead>
        <tr>
            <th>ID</th>
            <th>Imię</th>
            <th>Nazwisko</th>
            <th>Email</th>
            <th>Konto aktywne</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="user" items="${admins}">
            <tr>
                <td>${user.id}</td>
                <td>${user.firstName}</td>
                <td>${user.lastName}</td>
                <td>${user.email}</td>
                <td>
                    <c:choose>
                        <c:when test="${user.enabled}">Tak</c:when>
                        <c:otherwise>Nie</c:otherwise>
                    </c:choose>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <h3 class="mt-4">MANAGER</h3>
    <table class="table table-bordered mt-2">
        <thead>
        <tr>
            <th>ID</th>
            <th>Imię</th>
            <th>Nazwisko</th>
            <th>Email</th>
            <th>Konto aktywne</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="user" items="${managers}">
            <tr>
                <td>${user.id}</td>
                <td>${user.firstName}</td>
                <td>${user.lastName}</td>
                <td>${user.email}</td>
                <td>
                    <c:choose>
                        <c:when test="${user.enabled}">Tak</c:when>
                        <c:otherwise>Nie</c:otherwise>
                    </c:choose>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <h3 class="mt-4">CLIENT</h3>
    <table class="table table-bordered mt-2">
        <thead>
        <tr>
            <th>ID</th>
            <th>Imię</th>
            <th>Nazwisko</th>
            <th>Email</th>
            <th>Konto aktywne</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="user" items="${clients}">
            <tr>
                <td>${user.id}</td>
                <td>${user.firstName}</td>
                <td>${user.lastName}</td>
                <td>${user.email}</td>
                <td>
                    <c:choose>
                        <c:when test="${user.enabled}">Tak</c:when>
                        <c:otherwise>Nie</c:otherwise>
                    </c:choose>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <a href="${dashboardUrl}" class="btn btn-secondary mt-3">Powrót do panelu</a>
</div>
</body>
</html>