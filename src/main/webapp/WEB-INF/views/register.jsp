<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<fmt:setLocale value="${param.lang != null ? param.lang : pageContext.response.locale}" scope="session"/>
<fmt:setBundle basename="i18n/messages" />

<!DOCTYPE html>
<html>
<head>
    <title><fmt:message key="register.title"/></title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">

    <!-- Przełącznik języka -->
    <div class="text-end mb-3">
        <a href="?lang=pl" class="btn btn-sm btn-outline-secondary me-2">PL</a>
        <a href="?lang=en" class="btn btn-sm btn-outline-secondary">EN</a>
    </div>

    <h2 class="mb-4"><fmt:message key="register.heading"/></h2>

    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>

    <c:if test="${not empty captchaError}">
        <div class="alert alert-danger">${captchaError}</div>
    </c:if>

    <form:form method="post" modelAttribute="appUser" cssClass="needs-validation" novalidate="true">
        <div class="mb-3">
            <form:label path="firstName">
                <fmt:message key="register.firstname"/>
            </form:label>
            <form:input path="firstName" cssClass="form-control"/>
            <form:errors path="firstName" cssClass="text-danger"/>
        </div>

        <div class="mb-3">
            <form:label path="lastName">
                <fmt:message key="register.lastname"/>
            </form:label>
            <form:input path="lastName" cssClass="form-control"/>
            <form:errors path="lastName" cssClass="text-danger"/>
        </div>

        <div class="mb-3">
            <form:label path="email">
                <fmt:message key="register.email"/>
            </form:label>
            <form:input path="email" type="email" cssClass="form-control"/>
            <form:errors path="email" cssClass="text-danger"/>
        </div>

        <div class="mb-3">
            <form:label path="password">
                <fmt:message key="register.password"/>
            </form:label>
            <form:password path="password" cssClass="form-control"/>
            <form:errors path="password" cssClass="text-danger"/>
        </div>

        <script src="https://www.google.com/recaptcha/api.js" async defer></script>

        <div class="g-recaptcha mb-3" data-sitekey="6Ldqg18rAAAAAHXl8Q5XgMfyBjKOcqoz3CwEnP68"></div>

        <button type="submit" class="btn btn-primary">
            <fmt:message key="register.button"/>
        </button>
    </form:form>
</div>
</body>
</html>