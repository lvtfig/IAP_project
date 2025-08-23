<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Moje rezerwacje</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"/>
</head>
<body class="p-4">
<div class="container">
    <h2>Twoje aktywne rezerwacje</h2>

    <!-- Komunikaty -->
    <%--
    <c:if test="${not empty param.success}">
        <div class="alert alert-success mt-3">Operacja zakończona sukcesem: ${param.success}</div>
    </c:if>
    --%>
    <c:if test="${not empty param.error}">
        <div class="alert alert-danger mt-3">Błąd: ${param.error}</div>
    </c:if>

    <c:choose>
        <c:when test="${empty activeReservations}">
            <p class="mt-3">Brak aktywnych rezerwacji.</p>
        </c:when>
        <c:otherwise>
            <table class="table mt-3">
                <thead>
                <tr>
                    <th>Pojazd</th>
                    <th>Status</th>
                    <th>Utworzona</th>
                    <th>Akcja</th>
                    <th>Faktura</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="reservation" items="${activeReservations}" varStatus="loop">
                    <tr>
                        <td>${reservation.vehicle.model}</td>
                        <td>
                            <c:choose>
                                <c:when test="${reservation.status == 'PENDING'}">Oczekująca</c:when>
                                <c:when test="${reservation.status == 'CONFIRMED'}">Potwierdzona</c:when>
                                <c:when test="${reservation.status == 'COMPLETED'}">Zakończona</c:when>
                                <c:when test="${reservation.status == 'REJECTED'}">Odrzucona</c:when>
                                <c:when test="${reservation.status == 'CANCELLED_BY_USER'}">Anulowana</c:when>
                                <c:otherwise>${reservation.status}</c:otherwise>
                            </c:choose>
                        </td>
                        <td>${activeDates[loop.index]}</td>
                        <td>
                            <c:choose>
                                <c:when test="${reservation.status == 'PENDING'}">
                                    <form action="/reservation/cancel/${reservation.id}" method="post">
                                        <button class="btn btn-warning btn-sm">Anuluj</button>
                                    </form>
                                </c:when>
                                <c:when test="${reservation.status == 'CONFIRMED'}">
                                    <form action="/reservation/finish/${reservation.id}" method="post">
                                        <button class="btn btn-success btn-sm">Zakończ rezerwację</button>
                                    </form>
                                </c:when>
                                <c:otherwise>
                                    —
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <td>
                            <c:choose>
                                <c:when test="${reservation.status == 'CONFIRMED' || reservation.status == 'COMPLETED'}">
                                    <a href="/reservation/invoice/${reservation.id}" class="btn btn-primary btn-sm">Faktura</a>
                                </c:when>
                                <c:otherwise>
                                    <button class="btn btn-secondary btn-sm" disabled>Faktura</button>
                                </c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>

    <h3 class="mt-5">Historia rezerwacji</h3>
    <c:choose>
        <c:when test="${empty completedReservations}">
            <p class="mt-3">Brak zakończonych lub odrzuconych rezerwacji.</p>
        </c:when>
        <c:otherwise>
            <table class="table mt-3">
                <thead>
                <tr>
                    <th>Pojazd</th>
                    <th>Status</th>
                    <th>Utworzona</th>
                    <th>Faktura</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="reservation" items="${completedReservations}" varStatus="loop">
                    <tr>
                        <td>${reservation.vehicle.model}</td>
                        <td>
                            <c:choose>
                                <c:when test="${reservation.status == 'REJECTED'}">Rezerwacja odrzucona</c:when>
                                <c:when test="${reservation.status == 'CANCELLED_BY_USER'}">Rezerwacja anulowana</c:when>
                                <c:when test="${reservation.status == 'COMPLETED'}">Zakończona</c:when>
                                <c:otherwise>${reservation.status}</c:otherwise>
                            </c:choose>
                        </td>
                        <td>${historyDates[loop.index]}</td>
                        <td>
                            <c:choose>
                                <c:when test="${reservation.status == 'CONFIRMED' || reservation.status == 'COMPLETED'}">
                                    <a href="/reservation/invoice/${reservation.id}" class="btn btn-primary btn-sm">Faktura</a>
                                </c:when>
                                <c:otherwise>
                                    <button class="btn btn-secondary btn-sm" disabled>Faktura</button>
                                </c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>

    <a href="${dashboardUrl}" class="btn btn-secondary mt-3">Powrót do panelu</a>
</div>
</body>
</html>