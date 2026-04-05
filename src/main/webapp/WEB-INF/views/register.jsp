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
    <title>MobileStore - Registro</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="auth-container">
    <div class="auth-card">
        <div class="logo">📱 MobileStore</div>
        <h2>Crear Cuenta</h2>

        <c:if test="${not empty error}">
            <div class="alert alert-error">${error}</div>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}/register">
            <div class="form-group">
                <label>Nombre completo</label>
                <input type="text" name="fullName" required placeholder="Juan Pérez">
            </div>
            <div class="form-group">
                <label>Usuario</label>
                <input type="text" name="username" required placeholder="juanperez">
            </div>
            <div class="form-group">
                <label>Email</label>
                <input type="email" name="email" required placeholder="juan@email.com">
            </div>
            <div class="form-group">
                <label>Contraseña</label>
                <input type="password" name="password" required minlength="6">
            </div>
            <div class="form-group">
                <label>Dirección</label>
                <input type="text" name="address" required placeholder="Av. Principal 123">
            </div>
            <div class="form-group">
                <label>Ciudad</label>
                <select name="city" required>
                    <c:forEach var="city" items="${cities}">
                        <option value="${city}">${city}</option>
                    </c:forEach>
                </select>
            </div>
            <button type="submit" class="btn btn-primary btn-full">Registrarse</button>
        </form>
        <p class="auth-link">¿Ya tienes cuenta? <a href="${pageContext.request.contextPath}/login">Inicia sesión</a></p>
    </div>
</div>
</body>
</html>
