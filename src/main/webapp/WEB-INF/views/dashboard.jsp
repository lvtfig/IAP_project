<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="${param.lang != null ? param.lang : pageContext.response.locale}" scope="session"/>
<fmt:setBundle basename="i18n/messages"/>

<!DOCTYPE html>
<html>
<head>
    <title><fmt:message key="dashboard.title"/></title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">

    <!-- Language switch -->
    <div class="d-flex justify-content-end mb-3">
        <a href="?lang=pl" class="btn btn-sm btn-outline-secondary me-2">PL</a>
        <a href="?lang=en" class="btn btn-sm btn-outline-secondary">EN</a>
    </div>

    <h2><fmt:message key="dashboard.welcome"/></h2>
    <p><fmt:message key="dashboard.loggedInAs"/> <strong>${fullUserInfo}</strong></p>

    <div class="mt-4">
        <a href="/my-reservations" class="btn btn-outline-primary"><fmt:message key="dashboard.myReservations"/></a>
        <a href="/offer" class="btn btn-outline-secondary"><fmt:message key="dashboard.vehicleList"/></a>
        <a href="/logout" class="btn btn-outline-danger"><fmt:message key="dashboard.logout"/></a>
    </div>

</div>
</body>
</html>