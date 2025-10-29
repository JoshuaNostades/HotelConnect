
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>Inicio de sesion</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.4/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">

        <style>

            * {
                margin: 0;
                padding: 0;
                box-sizing: border-box;
            }

            /* El body y html deben ocupar toda la pantalla */
            html, body {
                height: 100%;
                overflow: hidden; /* Oculta cualquier scroll */
            }

            /* Asegura que el fondo y login-container usen altura completa */
            .full-screen-bg {
                height: 100vh;
                display: flex;
                flex-direction: column;
            }

            .login-container {
                flex-grow: 1;
                display: flex;
                align-items: center;
                justify-content: center;
            }


            body {
                background: linear-gradient(135deg, #f9f9f9 0%, #ffffff 100%);
                min-height: 100vh;
                font-family: 'Segoe UI', sans-serif;
            }

            .login-container {
                max-width: 400px;
                margin: 5% auto;
                padding: 40px;
                background: white;
                border-radius: 20px;
                box-shadow: 0 10px 30px rgba(0,0,0,0.1);
                text-align: center;
            }

            .brand-logo {
                width: 60px;
                margin-bottom: 20px;
            }

            .login-title {
                font-size: 32px;
                font-weight: bold;
                color: #444;
            }

            .forgot-link {
                color: #ec4d79;
                font-size: 14px;
                display: block;
                margin-top: 10px;
            }

            .btn-gradient {
                background: linear-gradient(to right, #EF7878, #EF7878);
                border: none;
                color: white;
                font-weight: bold;
            }

            .btn-gradient:hover {
                opacity: 0.9;
            }

            .top-right-links {
                position: absolute;
                top: 20px;
                right: 30px;
            }

            .top-right-links a {
                margin-left: 15px;
                color: #fff;
                font-weight: bold;
                text-decoration: none;
            }

            .top-banner {
                position: absolute;
                top: 0;
                right: 0;
                background: linear-gradient(135deg, #EF7878, #ff5c5c);
                width: 50%;
                height: 200px;
                border-bottom-left-radius: 50% 40%;
                z-index: -1;
            }

            .color-dots {
                position: absolute;
                bottom: 50px;
                right: 50px;
            }

            .circle {
                border-radius: 50%;
                position: absolute;
            }
            .top-right-links a {
                margin-left: 15px;
                color: #fff;
                font-weight: bold;
                text-decoration: none;
                position: relative;
                padding: 6px 10px;
                border-radius: 8px;
                transition: background-color 0.3s ease;
            }

            .top-right-links a:hover {
                background-color: #fff3cd; /* fondo amarillo claro tipo "highlight" */
                color: #000;               /* texto oscuro cuando se pasa el mouse */
            }

            .logo-top-left {
                position: absolute;
                top: 20px;
                left: 30px;
                z-index: 10;
            }

            .logo-text {
                font-size: 24px;
                font-weight: bold;
                color: #504e4e; /* morado elegante */
            }

            .login-heading {
                font-size: 32px;
                font-weight: 700;
                color: #3e3f5e;
                position: relative;
                display: inline-block;
                margin-bottom: 10px;
            }

            .login-heading::after {
                content: "";
                display: block;
                width: 100%;
                height: 4px;
                margin-top: 8px;
                border-radius: 2px;
                background: linear-gradient(to right, #ff9a9e, #fad0c4, #fad0c4, #a1c4fd, #c2e9fb);
            }

            .circle1 {
                background-color: #ffb347;
                width: 60px;
                height: 60px;
                right: 0;
                bottom: 60px;
            }
            .circle2 {
                background-color: #00c3ff;
                width: 100px;
                height: 100px;
                right: 80px;
                bottom: 0;
            }
            .circle3 {
                background-color: #0080ff;
                width: 60px;
                height: 60px;
                right: 130px;
                bottom: 80px;
            }
            .form-select:focus {
                border-color: #6f42c1;
                box-shadow: 0 0 0 0.25rem rgba(111, 66, 193, 0.25);
            }

            .form-check-input:checked {
                background-color: #dc3545; /* rojo Bootstrap */
                border-color: #dc3545;
            }

            /* Cambiar el color del checkbox en foco */
            .form-check-input:focus {
                border-color: #dc3545;
                box-shadow: 0 0 0 0.25rem rgba(220, 53, 69, 0.25);
            }
        </style>
    </head>

    <%@ page import="javax.servlet.http.HttpSession" %>
    <%

        if (session != null && session.getAttribute("trabajador") != null) {
            String rol = (String) session.getAttribute("rol");
            switch (rol) {
                case "Administrador":
                    response.sendRedirect("Menu/mAdmin.jsp");
                    break;
                case "Recepcionista":
                    response.sendRedirect("Menu/mRecep.jsp");
                    break;
                case "Gerente":
                    response.sendRedirect("Menu/mGeren.jsp");
                    break;
                default:
                    response.sendRedirect("index.jsp?error=rol");
                    break;
            }
            return; // importante para detener la ejecución de la página
        }
    %>

    <body class="full-screen-bg">








        <div class="logo-top-left d-flex align-items-center">
            <!-- <img src="irent.png"  class="me-2" style="width: 40px;"> -->
            <span class="logo-text">Hotel Smart</span>
        </div>

        <!-- Top banner with links -->
        <div class="top-banner"></div>
        <div class="top-right-links">
            <a href="#">Nostros</a>

            <a href="#">Activacion de cuenta</a>

        </div>

        <!-- Login Form -->
        <div class="login-container">
            <div class="login-card">
                <h2 class="login-heading">Inicio de sesión</h2>
                <p>Sistema de gestion de reservas y servicios  Hotel Smart</p>

                <a href="#" class="forgot-link">¿Olvidaste tu contraseña?</a>

                <br>
                <%                    String error = request.getParameter("error");
                    if (error != null) {
                        String mensaje = "";
                        switch (error) {
                            case "campos":
                                mensaje = "⚠️ Todos los campos son obligatorios.";
                                break;
                            case "credenciales":
                                mensaje = "❌ Usuario, contraseña o rol incorrecto.";
                                break;
                            case "conexion":
                                mensaje = "❌ Error al conectar con la base de datos.";
                                break;
                            case "rol":
                                mensaje = "❌ El rol seleccionado no tiene acceso.";
                                break;
                            case "sesion":
                                mensaje = "⚠️ Debes iniciar sesión para acceder al sistema.";
                                break;
                            default:
                                mensaje = "❌ Ha ocurrido un error inesperado.";
                        }
                %>
                <div class="alert alert-danger alert-dismissible fade show" role="alert">
                    <%= mensaje%>
                    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Cerrar"></button>
                </div>
                <%
                    }
                %>
                <form action="<%= request.getContextPath()%>/ServletTrabajador" method="post" autocomplete="off" class="">

                    <!-- Campo de correo -->
                    <div class="form-floating mt-3">
                        <div class="input-group">
                            <span class="input-group-text bg-white border-end-0">
                                <i class="bi bi-envelope-fill text-secondary"></i>
                            </span>
                            <div class="form-floating flex-grow-1">
                                <input type="email" class="form-control border-start-0" id="username" name="username"
                                       placeholder="Correo" required autocomplete="off">
                                <label for="username">Correo</label>
                            </div>
                        </div>
                    </div>

                    <!-- Campo de contraseña -->
                    <div class="form-floating mt-3">
                        <div class="input-group">
                            <span class="input-group-text bg-white border-end-0">
                                <i class="bi bi-lock-fill text-secondary"></i>
                            </span>
                            <div class="form-floating flex-grow-1 position-relative">
                                <input type="password" class="form-control border-start-0 pe-5" id="password" name="password"
                                       placeholder="Contraseña" required autocomplete="off">
                                <label for="password">Contraseña</label>
                                <i class="bi bi-eye-slash-fill position-absolute top-50 end-0 translate-middle-y me-3 text-secondary"
                                   id="togglePassword" style="cursor:pointer;"></i>
                            </div>
                        </div>
                    </div>

                    <script>
                        const togglePassword = document.querySelector("#togglePassword");
                        const passwordInput = document.querySelector("#password");

                        togglePassword.addEventListener("click", function () {
                            const type = passwordInput.getAttribute("type") === "password" ? "text" : "password";
                            passwordInput.setAttribute("type", type);
                            this.classList.toggle("bi-eye-fill");
                            this.classList.toggle("bi-eye-slash-fill");
                        });
                    </script>

                    <!-- Mantener sesión -->
                    <div class="form-check text-start mt-3 ms-1">
                        <input class="form-check-input" type="checkbox" value="true" id="rememberMe" name="rememberMe">
                        <label class="form-check-label" for="rememberMe">
                            Mantener sesión iniciada
                        </label>
                    </div>

                    <!-- Botón -->
                    <button type="submit" class="btn btn-primary btn-lg w-100 mt-4 rounded-4">Continuar</button>
                </form>
            </div>
        </div>

        <!-- Color dots decoration -->
        <div class="color-dots">
            <div class="circle circle1"></div>
            <div class="circle circle2"></div>
            <div class="circle circle3"></div>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.4/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>
