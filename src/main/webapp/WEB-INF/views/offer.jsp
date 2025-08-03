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
                        <form action="/reserve" method="post">
                            <input type="hidden" name="id" value="${vehicle.id}"/>
                            <button class="btn btn-primary" ${!vehicle.available ? "disabled" : ""}>
                                    ${vehicle.available ? "Zarezerwuj" : "Niedostępny"}
                            </button>
                        </form>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</div>
</body>
</html>