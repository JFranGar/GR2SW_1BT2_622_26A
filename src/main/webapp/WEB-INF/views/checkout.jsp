<%--
  Created by IntelliJ IDEA.
  User: jf_ch
  Date: 03/04/2026
  Time: 23:01
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>MobileStore - Pedido Confirmado</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<nav class="navbar">
    <div class="nav-brand">📱 MobileStore</div>
    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/logout" class="btn btn-danger">Salir</a>
    </div>
</nav>

<div class="container">
    <div class="success-card">
        <div class="success-icon">✅</div>
        <h2>¡Pedido Confirmado!</h2>
        <c:if test="${not empty sessionScope.lastOrder}">
            <p>Número de pedido: <strong>#${sessionScope.lastOrder.id}</strong></p>
            <div class="order-summary">
                <div class="summary-row"><span>Subtotal:</span><span>$${sessionScope.lastOrder.total}</span></div>
                <div class="summary-row"><span>IVA (15%):</span><span>$${sessionScope.lastOrder.iva}</span></div>
                <div class="summary-row"><span>Envío:</span><span>$${sessionScope.lastOrder.shippingCost}</span></div>
                <div class="summary-row total">
                    <span><strong>Total pagado:</strong></span>
                    <span><strong>$${sessionScope.lastOrder.grandTotal}</strong></span>
                </div>
            </div>
        </c:if>
        <p>Gracias por tu compra, <strong>${sessionScope.user.fullName}</strong>.</p>
        <p>Tu pedido será enviado a: ${sessionScope.user.address}, ${sessionScope.user.city}</p>
        <a href="${pageContext.request.contextPath}/products" class="btn btn-primary">Seguir comprando</a>
    </div>
</div>
</body>
</html>