<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Moje rezerwacje</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"/>
</head>
<body>
<div class="container mt-4">
    <h2>Twoje rezerwacje</h2>
    <c:choose>
        <c:when test="${not empty reservations}">
            <div class="row">
                <c:forEach var="reservation" items="${reservations}">
                    <div class="col-md-4">
                        <div class="card mb-4">
                            <img src="${reservation.vehicle.imageUrl}" class="card-img-top" alt="Pojazd">
                            <div class="card-body">
                                <h5 class="card-title">${reservation.vehicle.model}</h5>
                                <p>Rok: ${reservation.vehicle.year}</p>
                                <p>Konie mechaniczne: ${reservation.vehicle.horsepower}</p>
                                <p><strong>Status:</strong> Zarezerwowany</p>
                            </div>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </c:when>
        <c:otherwise>
            <p>Nie masz jeszcze żadnych rezerwacji.</p>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>