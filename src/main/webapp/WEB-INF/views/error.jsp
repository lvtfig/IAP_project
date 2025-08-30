<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<fmt:setLocale value="${param.lang != null ? param.lang : pageContext.response.locale}" scope="session"/>
<fmt:setBundle basename="i18n/messages"/>

<!DOCTYPE html>
<html>
<head>
    <title><fmt:message key="error.title"/></title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">

    <!-- Language switch -->
    <div class="d-flex justify-content-end mb-3">
        <a href="?lang=pl" class="btn btn-sm btn-outline-secondary me-2">PL</a>
        <a href="?lang=en" class="btn btn-sm btn-outline-secondary">EN</a>
    </div>

    <h2 class="text-danger"><fmt:message key="error.heading"/></h2>
    <p><fmt:message key="error.description"/></p>

    <a href="${pageContext.request.contextPath}/redirect-dashboard" class="btn btn-outline-primary">
        <fmt:message key="error.back.to.dashboard"/>
    </a>

</div>
</body>
</html>