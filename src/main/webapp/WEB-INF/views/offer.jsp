<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<fmt:setLocale value="${param.lang != null ? param.lang : pageContext.response.locale}" scope="session"/>
<fmt:setBundle basename="i18n/messages" />

<!DOCTYPE html>
<html>
<head>
    <title><fmt:message key="offer.title"/></title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"/>
</head>
<body>
<div class="container mt-4">

    <!-- Language Switcher -->
    <div class="text-end mb-3">
        <a href="?lang=pl" class="btn btn-sm btn-outline-secondary me-2">PL</a>
        <a href="?lang=en" class="btn btn-sm btn-outline-secondary">EN</a>
    </div>

    <h2><fmt:message key="offer.header"/></h2>
    <div class="row">
        <c:forEach var="vehicle" items="${vehicles}">
            <div class="col-md-4">
                <div class="card mb-4">
                    <img src="${vehicle.imageUrl}" class="card-img-top" alt="Pojazd">
                    <div class="card-body">
                        <h5 class="card-title">${vehicle.model}</h5>
                        <p><fmt:message key="offer.year"/>: ${vehicle.year}</p>
                        <p><fmt:message key="offer.horsepower"/>: ${vehicle.horsepower}</p>

                        <c:if test="${not empty vehicle.tags}">
                            <p><strong><fmt:message key="offer.tags"/>:</strong>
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
                                <button class="btn btn-secondary" disabled>
                                    <fmt:message key="offer.status.confirmed"/>
                                </button>
                            </c:when>
                            <c:when test="${isPending}">
                                <c:choose>
                                    <c:when test="${isPendingForUser}">
                                        <button class="btn btn-warning" disabled>
                                            <fmt:message key="offer.status.pending.yours"/>
                                        </button>
                                    </c:when>
                                    <c:otherwise>
                                        <button class="btn btn-secondary" disabled>
                                            <fmt:message key="offer.status.pending.other"/>
                                        </button>
                                    </c:otherwise>
                                </c:choose>
                            </c:when>
                            <c:otherwise>
                                <form action="/reserve/${vehicle.id}" method="post">
                                    <button class="btn btn-primary">
                                        <fmt:message key="offer.button.reserve"/>
                                    </button>
                                </form>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
    <a href="${dashboardUrl}" class="btn btn-secondary mt-3">
        <fmt:message key="offer.button.back"/>
    </a>
</div>
</body>
</html>