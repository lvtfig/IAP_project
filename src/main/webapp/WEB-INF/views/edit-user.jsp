<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>

<fmt:setBundle basename="i18n/messages"/>
<fmt:setLocale value="${sessionScope.lang != null ? sessionScope.lang : 'pl'}"/>

<html>
<head>
    <title><fmt:message key="user.edit.title"/></title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"/>
</head>
<body class="p-4">
<div class="container">

    <!-- Language switch -->
    <div class="text-end mb-3">
        <a href="?lang=pl" class="btn btn-outline-secondary btn-sm me-2">PL</a>
        <a href="?lang=en" class="btn btn-outline-secondary btn-sm">EN</a>
    </div>

    <h2><fmt:message key="user.edit.heading"/></h2>

    <form action="/edit-user/${user.id}" method="post">
        <div class="mb-3">
            <label for="firstName"><fmt:message key="user.firstName"/></label>
            <input type="text" class="form-control" id="firstName" name="firstName" value="${user.firstName}" required>
        </div>
        <div class="mb-3">
            <label for="lastName"><fmt:message key="user.lastName"/></label>
            <input type="text" class="form-control" id="lastName" name="lastName" value="${user.lastName}" required>
        </div>
        <div class="mb-3">
            <label for="email"><fmt:message key="user.email"/></label>
            <input type="email" class="form-control" id="email" name="email" value="${user.email}" required>
        </div>
        <div class="mb-3">
            <label for="enabled"><fmt:message key="user.enabled"/></label>
            <input type="hidden" name="enabled" value="${user.enabled}" />
            <input type="text" class="form-control" id="enabled" value="${user.enabled ? '✓' : '✗'}" disabled>
        </div>

        <c:if test="${pageContext.request.isUserInRole('ROLE_ADMIN')}">
            <div class="mb-3">
                <label for="roleId"><fmt:message key="user.role"/></label>
                <select name="roleId" class="form-select" id="roleId">
                    <c:forEach var="role" items="${allRoles}">
                        <option value="${role.id}" ${role.role == user.role.role ? 'selected' : ''}>
                                ${role.role}
                        </option>
                    </c:forEach>
                </select>
            </div>
        </c:if>

        <button type="submit" class="btn btn-primary">
            <fmt:message key="user.save"/>
        </button>
        <a href="/client-list" class="btn btn-secondary">
            <fmt:message key="user.cancel"/>
        </a>
    </form>
</div>
</body>
</html>