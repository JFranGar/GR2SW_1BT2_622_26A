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
    <title>MobileStore - Carrito</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<nav class="navbar">
    <div class="nav-brand">📱 MobileStore</div>
    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/products" class="btn btn-outline">← Seguir comprando</a>
        <a href="${pageContext.request.contextPath}/logout" class="btn btn-danger">Salir</a>
    </div>
</nav>

<div class="container">
    <h1>🛒 Mi Carrito</h1>

    <c:choose>
        <c:when test="${empty cart}">
            <div class="empty-state">
                <p>Tu carrito está vacío.</p>
                <a href="${pageContext.request.contextPath}/products" class="btn btn-primary">Ver productos</a>
            </div>
        </c:when>
        <c:otherwise>
            <div class="cart-layout">
                <div class="cart-items">
                    <c:forEach var="item" items="${cart}">
                        <div class="cart-item">
                            <img src="${item.product.imageUrl}" alt="${item.product.name}" class="cart-img">
                            <div class="cart-item-info">
                                <h4>${item.product.name}</h4>
                                <p>${item.product.brand} · ${item.product.type}</p>
                                <p class="price">$${item.product.price} c/u</p>
                            </div>
                            <div class="cart-item-actions">
                                <form method="post" action="${pageContext.request.contextPath}/cart" class="inline-form">
                                    <input type="hidden" name="action" value="update">
                                    <input type="hidden" name="productId" value="${item.product.id}">
                                    <input type="number" name="quantity" value="${item.quantity}" min="1" class="qty-input"
                                           onchange="this.form.submit()">
                                </form>
                                <span class="item-subtotal">$${item.subtotal}</span>
                                <form method="post" action="${pageContext.request.contextPath}/cart">
                                    <input type="hidden" name="action" value="remove">
                                    <input type="hidden" name="productId" value="${item.product.id}">
                                    <button type="submit" class="btn btn-danger btn-sm">✕</button>
                                </form>
                            </div>
                        </div>
                    </c:forEach>
                </div>

                <div class="cart-summary">
                    <h3>Resumen del pedido</h3>
                    <div class="summary-row">
                        <span>Subtotal:</span>
                        <span>$${subtotal}</span>
                    </div>
                    <div class="summary-row">
                        <span>IVA (15%):</span>
                        <span>$${iva}</span>
                    </div>
                    <div class="summary-row">
                        <span>Envío a ${sessionScope.user.city}:</span>
                        <span>$${shipping}</span>
                    </div>
                    <div class="summary-row total">
                        <span><strong>TOTAL:</strong></span>
                        <span><strong>$${grandTotal}</strong></span>
                    </div>
                    <form method="post" action="${pageContext.request.contextPath}/checkout">
                        <button type="submit" class="btn btn-primary btn-full">Confirmar Pedido ✓</button>
                    </form>
                </div>
            </div>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>
