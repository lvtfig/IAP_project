<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<fmt:setBundle basename="i18n/messages"/>
<fmt:setLocale value="${sessionScope.lang != null ? sessionScope.lang : 'pl'}"/>

<!DOCTYPE html>
<html>
<head>
    <title><fmt:message key="reservations.all.title"/></title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"/>
</head>
<body class="p-4">
<div class="container">

    <!-- Language switch -->
    <div class="text-end mb-3">
        <a href="?lang=pl" class="btn btn-outline-secondary btn-sm me-2">PL</a>
        <a href="?lang=en" class="btn btn-outline-secondary btn-sm">EN</a>
    </div>

    <h2><fmt:message key="reservations.all.heading"/></h2>

    <table class="table mt-4">
        <thead>
        <tr>
            <th><fmt:message key="reservation.id"/></th>
            <th><fmt:message key="reservation.vehicle"/></th>
            <th><fmt:message key="reservation.user"/></th>
            <th><fmt:message key="reservation.status"/></th>
            <th><fmt:message key="reservation.dateCreated"/></th>
            <th><fmt:message key="reservation.action"/></th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="reservation" items="${reservations}" varStatus="loop">
            <tr>
                <td>${reservation.id}</td>
                <td>${reservation.vehicle.model}</td>
                <td>
                    <c:choose>
                        <c:when test="${reservation.customer != null}">
                            ${reservation.customer.email}
                        </c:when>
                        <c:otherwise>—</c:otherwise>
                    </c:choose>
                </td>
                <td>
                    <c:choose>
                        <c:when test="${reservation.status == 'PENDING'}"><fmt:message key="reservation.status.pending"/></c:when>
                        <c:when test="${reservation.status == 'CONFIRMED'}"><fmt:message key="reservation.status.confirmed"/></c:when>
                        <c:when test="${reservation.status == 'COMPLETED'}"><fmt:message key="reservation.status.completed"/></c:when>
                        <c:when test="${reservation.status == 'REJECTED'}"><fmt:message key="reservation.status.rejected"/></c:when>
                        <c:when test="${reservation.status == 'CANCELLED_BY_USER'}"><fmt:message key="reservation.status.cancelled"/></c:when>
                        <c:otherwise>${reservation.status}</c:otherwise>
                    </c:choose>
                </td>
                <td>${formattedDates[loop.index]}</td>
                <td>
                    <c:choose>
                        <c:when test="${reservation.status == 'PENDING'}">
                            <form action="/reservation/accept/${reservation.id}" method="post" style="display:inline;">
                                <button class="btn btn-success btn-sm"><fmt:message key="reservation.accept"/></button>
                            </form>
                            <form action="/reservation/reject/${reservation.id}" method="post" style="display:inline;">
                                <button class="btn btn-danger btn-sm"><fmt:message key="reservation.reject"/></button>
                            </form>
                        </c:when>
                        <c:otherwise>—</c:otherwise>
                    </c:choose>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <a href="${dashboardUrl}" class="btn btn-secondary mt-3">
        <fmt:message key="user.back.to.dashboard"/>
    </a>

</div>
</body>
</html>