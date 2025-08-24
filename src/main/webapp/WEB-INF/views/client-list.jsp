<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<fmt:setBundle basename="i18n/messages"/>
<fmt:setLocale value="${sessionScope.lang != null ? sessionScope.lang : 'pl'}"/>

<!DOCTYPE html>
<html>
<head>
    <title><fmt:message key="user.list.title"/></title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"/>
</head>
<body class="p-4">
<div class="container">

    <!-- Language switch -->
    <div class="text-end mb-3">
        <a href="?lang=pl" class="btn btn-outline-secondary btn-sm me-2">PL</a>
        <a href="?lang=en" class="btn btn-outline-secondary btn-sm">EN</a>
    </div>

    <c:if test="${not empty flashSuccess}">
        <div class="alert alert-success">
            <fmt:message key="${flashSuccess}"/>
        </div>
    </c:if>
    <c:if test="${not empty flashError}">
        <div class="alert alert-danger">
            <fmt:message key="${flashError}"/>
        </div>
    </c:if>

    <h2 class="mb-4"><fmt:message key="user.list.heading"/></h2>

    <c:forEach var="section" items="${['ADMIN', 'MANAGER', 'CLIENT']}">
        <h3 class="mt-4"><fmt:message key="user.role.${section}"/></h3>
        <table class="table table-bordered mt-2">
            <thead>
            <tr>
                <th><fmt:message key="user.id"/></th>
                <th><fmt:message key="user.firstName"/></th>
                <th><fmt:message key="user.lastName"/></th>
                <th><fmt:message key="user.email"/></th>
                <th><fmt:message key="user.enabled"/></th>
                <th><fmt:message key="user.actions"/></th>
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
                            <c:when test="${user.enabled}"><fmt:message key="user.enabled.yes"/></c:when>
                            <c:otherwise><fmt:message key="user.enabled.no"/></c:otherwise>
                        </c:choose>
                    </td>
                    <td>
                        <a href="/edit-user/${user.id}" class="btn btn-sm btn-outline-primary">
                            <fmt:message key="user.edit"/>
                        </a>
                        <form action="/delete-user/${user.id}" method="post" style="display:inline;">
                            <sec:csrfInput/>
                            <button type="submit" class="btn btn-sm btn-outline-danger"
                                    onclick="return confirm('<fmt:message key="user.confirm.delete"/>');">
                                <fmt:message key="user.delete"/>
                            </button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:forEach>

    <a href="${dashboardUrl}" class="btn btn-secondary mt-3">
        <fmt:message key="user.back.to.dashboard"/>
    </a>
</div>
</body>
</html>