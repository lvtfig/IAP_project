<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="${param.lang != null ? param.lang : pageContext.response.locale}" scope="session"/>
<fmt:setBundle basename="i18n/messages"/>

<!DOCTYPE html>
<html>
<head>
    <title><fmt:message key="dashboard.admin.title"/></title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">

    <!-- Language switch -->
    <div class="d-flex justify-content-end mb-3">
        <a href="?lang=pl" class="btn btn-sm btn-outline-secondary me-2">PL</a>
        <a href="?lang=en" class="btn btn-sm btn-outline-secondary">EN</a>
    </div>

    <h2><fmt:message key="dashboard.admin.welcome"/></h2>
    <p><fmt:message key="dashboard.admin.loggedInAs"/> <strong>${fullUserInfo}</strong></p>

    <div class="mt-4">
        <a href="/my-reservations" class="btn btn-outline-primary me-2"><fmt:message key="dashboard.admin.myReservations"/></a>
        <a href="/offer" class="btn btn-outline-secondary me-2"><fmt:message key="dashboard.admin.vehicleList"/></a>

        <a href="/all-reservations" class="btn btn-outline-success me-2"><fmt:message key="dashboard.admin.allReservations"/></a>
        <a href="/client-list" class="btn btn-outline-info me-2"><fmt:message key="dashboard.admin.clientList"/></a>

        <a href="/logout" class="btn btn-outline-danger"><fmt:message key="dashboard.admin.logout"/></a>
    </div>

    <div class="mt-4">
        <p><fmt:message key="dashboard.admin.description"/></p>
    </div>
</div>
</body>
</html>