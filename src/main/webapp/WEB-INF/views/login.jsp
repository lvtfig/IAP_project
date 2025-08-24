<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<fmt:setLocale value="${param.lang != null ? param.lang : pageContext.response.locale}" scope="session"/>
<fmt:setBundle basename="i18n/messages"/>

<!DOCTYPE html>
<html>
<head>
    <title><fmt:message key="login.title"/></title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">

    <!-- Przełącznik języka -->
    <div class="text-end mb-3">
        <a href="?lang=pl" class="btn btn-sm btn-outline-secondary me-2">PL</a>
        <a href="?lang=en" class="btn btn-sm btn-outline-secondary">EN</a>
    </div>

    <h2 class="mb-4"><fmt:message key="login.heading"/></h2>

    <c:if test="${param.error == 'true'}">
        <div class="alert alert-danger">
            <fmt:message key="login.error"/>
        </div>
    </c:if>

    <c:if test="${param.logout == 'true'}">
        <div class="alert alert-success">
            <fmt:message key="login.logout"/>
        </div>
    </c:if>

    <c:if test="${param.expired == 'true'}">
        <div class="alert alert-warning">
            <fmt:message key="login.expired"/>
        </div>
    </c:if>

    <form action="/login" method="post" class="needs-validation">
        <div class="mb-3">
            <label for="username" class="form-label">
                <fmt:message key="login.email"/>
            </label>
            <input type="text" name="username" id="username" class="form-control" required />
        </div>
        <div class="mb-3">
            <label for="password" class="form-label">
                <fmt:message key="login.password"/>
            </label>
            <input type="password" name="password" id="password" class="form-control" required />
        </div>
        <button type="submit" class="btn btn-primary">
            <fmt:message key="login.button"/>
        </button>
    </form>

    <div class="mt-3">
        <p><fmt:message key="login.noaccount"/> <a href="/register"><fmt:message key="login.register"/></a></p>
    </div>
</div>
</body>
</html>