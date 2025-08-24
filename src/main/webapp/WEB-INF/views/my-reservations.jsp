<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<fmt:setLocale value="${param.lang != null ? param.lang : pageContext.response.locale}" scope="session"/>
<fmt:setBundle basename="i18n/messages" />

<!DOCTYPE html>
<html>
<head>
    <title><fmt:message key="reservations.title"/></title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"/>
</head>
<body class="p-4">
<div class="container">

    <!-- Language Switcher -->
    <div class="text-end mb-3">
        <a href="?lang=pl" class="btn btn-sm btn-outline-secondary me-2">PL</a>
        <a href="?lang=en" class="btn btn-sm btn-outline-secondary">EN</a>
    </div>

    <h2><fmt:message key="reservations.active.header"/></h2>

    <c:if test="${not empty param.error}">
        <div class="alert alert-danger mt-3"><fmt:message key="reservations.error"/>: ${param.error}</div>
    </c:if>

    <c:choose>
        <c:when test="${empty activeReservations}">
            <p class="mt-3"><fmt:message key="reservations.no.active"/></p>
        </c:when>
        <c:otherwise>
            <table class="table mt-3">
                <thead>
                <tr>
                    <th><fmt:message key="reservations.vehicle"/></th>
                    <th><fmt:message key="reservations.status"/></th>
                    <th><fmt:message key="reservations.created"/></th>
                    <th><fmt:message key="reservations.action"/></th>
                    <th><fmt:message key="reservations.invoice"/></th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="reservation" items="${activeReservations}" varStatus="loop">
                    <tr>
                        <td>${reservation.vehicle.model}</td>
                        <td>
                            <c:choose>
                                <c:when test="${reservation.status == 'PENDING'}"><fmt:message key="reservations.status.pending"/></c:when>
                                <c:when test="${reservation.status == 'CONFIRMED'}"><fmt:message key="reservations.status.confirmed"/></c:when>
                                <c:when test="${reservation.status == 'COMPLETED'}"><fmt:message key="reservations.status.completed"/></c:when>
                                <c:when test="${reservation.status == 'REJECTED'}"><fmt:message key="reservations.status.rejected"/></c:when>
                                <c:when test="${reservation.status == 'CANCELLED_BY_USER'}"><fmt:message key="reservations.status.cancelled"/></c:when>
                                <c:otherwise>${reservation.status}</c:otherwise>
                            </c:choose>
                        </td>
                        <td>${activeDates[loop.index]}</td>
                        <td>
                            <c:choose>
                                <c:when test="${reservation.status == 'PENDING'}">
                                    <form action="/reservation/cancel/${reservation.id}" method="post">
                                        <button class="btn btn-warning btn-sm"><fmt:message key="reservations.button.cancel"/></button>
                                    </form>
                                </c:when>
                                <c:when test="${reservation.status == 'CONFIRMED'}">
                                    <form action="/reservation/finish/${reservation.id}" method="post">
                                        <button class="btn btn-success btn-sm"><fmt:message key="reservations.button.finish"/></button>
                                    </form>
                                </c:when>
                                <c:otherwise>—</c:otherwise>
                            </c:choose>
                        </td>
                        <td>
                            <c:choose>
                                <c:when test="${reservation.status == 'CONFIRMED' || reservation.status == 'COMPLETED'}">
                                    <a href="/reservation/invoice/${reservation.id}" class="btn btn-primary btn-sm"><fmt:message key="reservations.button.invoice"/></a>
                                </c:when>
                                <c:otherwise>
                                    <button class="btn btn-secondary btn-sm" disabled><fmt:message key="reservations.button.invoice"/></button>
                                </c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>

    <h3 class="mt-5"><fmt:message key="reservations.history.header"/></h3>
    <c:choose>
        <c:when test="${empty completedReservations}">
            <p class="mt-3"><fmt:message key="reservations.no.history"/></p>
        </c:when>
        <c:otherwise>
            <table class="table mt-3">
                <thead>
                <tr>
                    <th><fmt:message key="reservations.vehicle"/></th>
                    <th><fmt:message key="reservations.status"/></th>
                    <th><fmt:message key="reservations.created"/></th>
                    <th><fmt:message key="reservations.invoice"/></th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="reservation" items="${completedReservations}" varStatus="loop">
                    <tr>
                        <td>${reservation.vehicle.model}</td>
                        <td>
                            <c:choose>
                                <c:when test="${reservation.status == 'REJECTED'}"><fmt:message key="reservations.status.rejected"/></c:when>
                                <c:when test="${reservation.status == 'CANCELLED_BY_USER'}"><fmt:message key="reservations.status.cancelled"/></c:when>
                                <c:when test="${reservation.status == 'COMPLETED'}"><fmt:message key="reservations.status.completed"/></c:when>
                                <c:otherwise>${reservation.status}</c:otherwise>
                            </c:choose>
                        </td>
                        <td>${historyDates[loop.index]}</td>
                        <td>
                            <c:choose>
                                <c:when test="${reservation.status == 'CONFIRMED' || reservation.status == 'COMPLETED'}">
                                    <a href="/reservation/invoice/${reservation.id}" class="btn btn-primary btn-sm"><fmt:message key="reservations.button.invoice"/></a>
                                </c:when>
                                <c:otherwise>
                                    <button class="btn btn-secondary btn-sm" disabled><fmt:message key="reservations.button.invoice"/></button>
                                </c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>

    <a href="${dashboardUrl}" class="btn btn-secondary mt-3"><fmt:message key="reservations.button.back"/></a>
</div>
</body>
</html>