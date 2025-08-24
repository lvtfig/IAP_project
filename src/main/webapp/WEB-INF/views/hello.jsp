<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="${param.lang != null ? param.lang : pageContext.response.locale}" scope="session"/>
<fmt:setBundle basename="i18n/messages"/>

<!DOCTYPE html>
<html>
<head>
    <title><fmt:message key="hello.title"/></title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"/>
</head>
<body class="bg-light">
<div class="container text-center mt-5">

    <!-- Przełącznik języka -->
    <div class="text-end mb-4">
        <a href="?lang=pl" class="btn btn-sm btn-outline-secondary me-2">PL</a>
        <a href="?lang=en" class="btn btn-sm btn-outline-secondary">EN</a>
    </div>

    <h1 class="mb-4"><fmt:message key="hello.heading"/></h1>
    <a href="/login" class="btn btn-primary me-2">
        <fmt:message key="hello.login"/>
    </a>
    <a href="/register" class="btn btn-secondary">
        <fmt:message key="hello.register"/>
    </a>
</div>
</body>
</html>