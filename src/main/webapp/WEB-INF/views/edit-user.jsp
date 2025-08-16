<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <title>Edycja użytkownika</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"/>
</head>
<body class="p-4">
<div class="container">
    <h2>Edycja użytkownika</h2>
    <form action="/edit-user/${user.id}" method="post">
        <div class="mb-3">
            <label>Imię</label>
            <input type="text" class="form-control" name="firstName" value="${user.firstName}" required>
        </div>
        <div class="mb-3">
            <label>Nazwisko</label>
            <input type="text" class="form-control" name="lastName" value="${user.lastName}" required>
        </div>
        <div class="mb-3">
            <label>Email</label>
            <input type="email" class="form-control" name="email" value="${user.email}" required>
        </div>
        <div class="mb-3">
            <label>Aktywny</label>
            <input type="hidden" name="enabled" value="${user.enabled}" />
        </div>

        <c:if test="${pageContext.request.isUserInRole('ROLE_ADMIN')}">
            <div class="mb-3">
                <label>Rola</label>
                <select name="roleId" class="form-select">
                    <c:forEach var="role" items="${allRoles}">
                        <option value="${role.id}" ${role.role == user.role.role ? 'selected' : ''}>${role.role}</option>
                    </c:forEach>
                </select>
            </div>
        </c:if>

        <button type="submit" class="btn btn-primary">Zapisz zmiany</button>
        <a href="/client-list" class="btn btn-secondary">Anuluj</a>
    </form>
</div>
</body>
</html>