<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Rejestracja</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <h2 class="mb-4">Rejestracja nowego użytkownika</h2>

    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>

    <c:if test="${not empty captchaError}">
        <div class="alert alert-danger">${captchaError}</div>
    </c:if>

    <form:form method="post" modelAttribute="appUser" cssClass="needs-validation" novalidate="true">
        <div class="mb-3">
            <form:label path="firstName">Imię</form:label>
            <form:input path="firstName" cssClass="form-control"/>
            <form:errors path="firstName" cssClass="text-danger"/>
        </div>

        <div class="mb-3">
            <form:label path="lastName">Nazwisko</form:label>
            <form:input path="lastName" cssClass="form-control"/>
            <form:errors path="lastName" cssClass="text-danger"/>
        </div>

        <div class="mb-3">
            <form:label path="email">E-mail</form:label>
            <form:input path="email" type="email" cssClass="form-control"/>
            <form:errors path="email" cssClass="text-danger"/>
        </div>

        <div class="mb-3">
            <form:label path="password">Hasło</form:label>
            <form:password path="password" cssClass="form-control"/>
            <form:errors path="password" cssClass="text-danger"/>
        </div>

        <script src="https://www.google.com/recaptcha/api.js" async defer></script>

        <div class="g-recaptcha mb-3" data-sitekey="6Ldqg18rAAAAAHXl8Q5XgMfyBjKOcqoz3CwEnP68"></div>

        <button type="submit" class="btn btn-primary">Zarejestruj się</button>
    </form:form>
</div>
</body>
</html>