<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="${param.lang != null ? param.lang : pageContext.response.locale}" scope="session"/>
<fmt:setBundle basename="i18n/messages"/>

<!DOCTYPE html>
<html>
<head>
    <title><fmt:message key="register.success.title"/></title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">
<div class="container mt-5">

    <!-- Przełącznik języka -->
    <div class="text-end mb-3">
        <a href="?lang=pl" class="btn btn-sm btn-outline-secondary me-2">PL</a>
        <a href="?lang=en" class="btn btn-sm btn-outline-secondary">EN</a>
    </div>

    <div class="alert alert-success">
        <fmt:message key="register.success.message"/>
    </div>
    <a href="/login" class="btn btn-primary">
        <fmt:message key="register.success.button"/>
    </a>
</div>
</body>
</html>