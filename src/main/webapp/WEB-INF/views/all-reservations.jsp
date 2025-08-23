<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Wszystkie rezerwacje</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"/>
</head>
<body class="p-4">
<h2>Lista wszystkich rezerwacji</h2>

<table class="table mt-4">
    <thead>
    <tr>
        <th>ID</th>
        <th>Pojazd</th>
        <th>Użytkownik</th>
        <th>Status</th>
        <th>Data utworzenia</th>
        <th>Akcja</th>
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
                    <c:otherwise>
                        —
                    </c:otherwise>
                </c:choose>
            </td>
            <td>
                <c:choose>
                    <c:when test="${reservation.status == 'PENDING'}">Oczekująca</c:when>
                    <c:when test="${reservation.status == 'CONFIRMED'}">Potwierdzona</c:when>
                    <c:when test="${reservation.status == 'COMPLETED'}">Zakończona</c:when>
                    <c:when test="${reservation.status == 'REJECTED'}">Rezerwacja odrzucona</c:when>
                    <c:when test="${reservation.status == 'CANCELLED_BY_USER'}">Rezerwacja anulowana</c:when>
                    <c:otherwise>${reservation.status}</c:otherwise>
                </c:choose>
            </td>
            <td>${formattedDates[loop.index]}</td>
            <td>
                <c:choose>
                    <c:when test="${reservation.status == 'PENDING'}">
                        <form action="/reservation/accept/${reservation.id}" method="post" style="display:inline;">
                            <button class="btn btn-success btn-sm">Akceptuj</button>
                        </form>
                        <form action="/reservation/reject/${reservation.id}" method="post" style="display:inline;">
                            <button class="btn btn-danger btn-sm">Odrzuć</button>
                        </form>
                    </c:when>
                    <c:otherwise>
                        —
                    </c:otherwise>
                </c:choose>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<a href="${dashboardUrl}" class="btn btn-secondary mt-3">Powrót do panelu</a>
</body>
</html>