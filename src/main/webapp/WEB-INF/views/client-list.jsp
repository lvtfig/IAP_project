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

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger">${errorMessage}</div>
    </c:if>

    <h2 class="mb-4">Lista użytkowników</h2>

    <c:forEach var="section" items="${['ADMIN', 'MANAGER', 'CLIENT']}">
        <h3 class="mt-4">${section}</h3>
        <table class="table table-bordered mt-2">
            <thead>
            <tr>
                <th>ID</th>
                <th>Imię</th>
                <th>Nazwisko</th>
                <th>Email</th>
                <th>Konto aktywne</th>
                <th>Akcje</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="user" items="${section == 'ADMIN' ? admins : (section == 'MANAGER' ? managers : clients)}">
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
                    <td>
                        <a href="/edit-user/${user.id}" class="btn btn-sm btn-outline-primary">Edytuj</a>
                        <form action="/delete-user/${user.id}" method="post" style="display:inline;">
                            <sec:csrfInput/>
                            <button type="submit" class="btn btn-sm btn-outline-danger"
                                    onclick="return confirm('Czy na pewno chcesz usunąć tego użytkownika?');">
                                Usuń
                            </button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:forEach>

    <a href="${dashboardUrl}" class="btn btn-secondary mt-3">Powrót do panelu</a>
</div>
</body>
</html>