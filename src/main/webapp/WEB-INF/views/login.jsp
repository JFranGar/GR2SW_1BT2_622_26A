<%--
  Created by IntelliJ IDEA.
  User: jf_ch
  Date: 03/04/2026
  Time: 23:00
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>MobileStore - Login</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="auth-container">
    <div class="auth-card">
        <div class="logo">📱 MobileStore</div>
        <h2>Iniciar Sesión</h2>

        <% if (request.getParameter("registered") != null) { %>
        <div class="alert alert-success">¡Registro exitoso! Ahora puedes iniciar sesión.</div>
        <% } %>
        <% if (request.getAttribute("error") != null) { %>
        <div class="alert alert-error">${error}</div>
        <% } %>

        <form method="post" action="${pageContext.request.contextPath}/login">
            <div class="form-group">
                <label>Usuario</label>
                <input type="text" name="username" required placeholder="Tu usuario">
            </div>
            <div class="form-group">
                <label>Contraseña</label>
                <input type="password" name="password" required placeholder="Tu contraseña">
            </div>
            <button type="submit" class="btn btn-primary btn-full">Ingresar</button>
        </form>
        <p class="auth-link">¿No tienes cuenta? <a href="${pageContext.request.contextPath}/register">Regístrate aquí</a></p>
    </div>
</div>
</body>
</html>
