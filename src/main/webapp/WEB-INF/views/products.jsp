<%--
  Created by IntelliJ IDEA.
  User: jf_ch
  Date: 03/04/2026
  Time: 23:00
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>MobileStore - Productos</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<nav class="navbar">
    <div class="nav-brand">📱 MobileStore</div>
    <div class="nav-links">
        <span>Hola, <strong>${sessionScope.user.fullName}</strong></span>
        <a href="${pageContext.request.contextPath}/cart" class="btn btn-outline">🛒 Carrito</a>
        <a href="${pageContext.request.contextPath}/logout" class="btn btn-danger">Salir</a>
    </div>
</nav>

<div class="container">
    <h1>Nuestros Dispositivos</h1>

    <!-- Filtros -->
    <form method="get" action="${pageContext.request.contextPath}/products" class="filter-form">
        <div class="filter-group">
            <label>Marca</label>
            <select name="brand">
                <option value="">Todas</option>
                <c:forEach var="b" items="${brands}">
                    <option value="${b}" ${b == selectedBrand ? 'selected' : ''}>${b}</option>
                </c:forEach>
            </select>
        </div>
        <div class="filter-group">
            <label>Tipo</label>
            <select name="type">
                <option value="">Todos</option>
                <c:forEach var="t" items="${types}">
                    <option value="${t}" ${t == selectedType ? 'selected' : ''}>${t}</option>
                </c:forEach>
            </select>
        </div>
        <div class="filter-group">
            <label>Precio mín ($)</label>
            <input type="number" name="minPrice" value="${minPrice}" placeholder="0" min="0">
        </div>
        <div class="filter-group">
            <label>Precio máx ($)</label>
            <input type="number" name="maxPrice" value="${maxPrice}" placeholder="9999" min="0">
        </div>
        <button type="submit" class="btn btn-primary">Filtrar</button>
        <a href="${pageContext.request.contextPath}/products" class="btn btn-outline">Limpiar</a>
    </form>

    <!-- Productos -->
    <div class="products-grid">
        <c:forEach var="p" items="${products}">
            <div class="product-card">
                <img src="${p.imageUrl}" alt="${p.name}" class="product-img">
                <div class="product-info">
                    <span class="product-badge">${p.type}</span>
                    <h3>${p.name}</h3>
                    <p class="product-brand">${p.brand}</p>
                    <p class="product-desc">${p.description}</p>
                    <div class="product-footer">
                        <span class="product-price">$${p.price}</span>
                        <form method="post" action="${pageContext.request.contextPath}/cart">
                            <input type="hidden" name="action" value="add">
                            <input type="hidden" name="productId" value="${p.id}">
                            <input type="number" name="quantity" value="1" min="1" max="${p.stock}" class="qty-input">
                            <button type="submit" class="btn btn-primary">Agregar 🛒</button>
                        </form>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>

    <c:if test="${empty products}">
        <div class="empty-state">
            <p>No se encontraron productos con los filtros seleccionados.</p>
            <a href="${pageContext.request.contextPath}/products" class="btn btn-primary">Ver todos</a>
        </div>
    </c:if>
</div>
</body>
</html>
