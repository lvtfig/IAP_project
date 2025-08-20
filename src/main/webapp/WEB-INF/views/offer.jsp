<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Oferta pojazdów</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"/>
</head>
<body>
<div class="container mt-4">
    <h2>Oferta pojazdów</h2>
    <div class="row">
        <c:forEach var="vehicle" items="${vehicles}">
            <div class="col-md-4">
                <div class="card mb-4">
                    <img src="${vehicle.imageUrl}" class="card-img-top" alt="Pojazd">
                    <div class="card-body">
                        <h5 class="card-title">${vehicle.model}</h5>
                        <p>Rok: ${vehicle.year}</p>
                        <p>Konie mechaniczne: ${vehicle.horsepower}</p>

                        <c:if test="${not empty vehicle.tags}">
                            <p><strong>Tagi:</strong>
                                <c:forEach var="tag" items="${vehicle.tags}">
                                    <span class="badge bg-info text-dark">${tag.name}</span>
                                </c:forEach>
                            </p>
                        </c:if>

                        <c:set var="isConfirmed" value="false"/>
                        <c:set var="isPending" value="false"/>
                        <c:set var="isPendingForUser" value="false"/>

                        <c:forEach var="r" items="${confirmedReservations}">
                            <c:if test="${r.vehicle.id == vehicle.id}">
                                <c:set var="isConfirmed" value="true"/>
                            </c:if>
                        </c:forEach>

                        <c:forEach var="r" items="${pendingReservations}">
                            <c:if test="${r.vehicle.id == vehicle.id}">
                                <c:set var="isPending" value="true"/>
                                <c:if test="${r.customer.email == currentUserEmail}">
                                    <c:set var="isPendingForUser" value="true"/>
                                </c:if>
                            </c:if>
                        </c:forEach>

                        <c:choose>
                            <c:when test="${isConfirmed}">
                                <button class="btn btn-secondary" disabled>Zarezerwowany</button>
                            </c:when>
                            <c:when test="${isPending}">
                                <c:choose>
                                    <c:when test="${isPendingForUser}">
                                        <button class="btn btn-warning" disabled>Oczekiwanie na rezerwację</button>
                                    </c:when>
                                    <c:otherwise>
                                        <button class="btn btn-secondary" disabled>Niedostępny (oczekuje)</button>
                                    </c:otherwise>
                                </c:choose>
                            </c:when>
                            <c:otherwise>
                                <form action="/reserve/${vehicle.id}" method="post">
                                    <button class="btn btn-primary">Zarezerwuj</button>
                                </form>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
    <a href="${dashboardUrl}" class="btn btn-secondary mt-3">Powrót do panelu</a>
</div>
</body>
</html>