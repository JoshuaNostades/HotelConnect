<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
        <title>Panel Principal</title>

        <!-- Bootstrap -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

        <!-- Bootstrap Icons -->
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

        <link href="../styleMenu.css" rel="stylesheet" type="text/css"/>
    </head>

    <body class="bg-light">
        <div id="sidebar" class="shadow">
            <div class="profile-section">
                <img src="https://i.pravatar.cc/100" alt="Avatar">
                <div class="profile-info">
                    <h6>John Doe</h6>
                    <small>usuario</small>
                    <small>john@example.com</small>
                </div>
            </div>

            <!-- NAV -->
            <nav class="sidebar-nav nav flex-column px-1" id="sidebarNav">




                 <a class="nav-link" href="<%= request.getContextPath()%>/vCliente/vListCliente.jsp"><i class="bi bi-people-fill"></i><span class="label">Clientes</span></a>
                <a class="nav-link" href="<%= request.getContextPath()%>/vReserva/vListReserva.jsp"><i class="bi bi-calendar-check-fill"></i><span class="label">Reservas</span></a>
                
                <a class="nav-link" href="#"><i class="bi bi-cash-stack"></i><span class="label">Pagos</span></a>
                <a class="nav-link" href="#"><i class="bi bi-gear-fill"></i><span class="label">Configuración</span></a>
                <a href="#" class="nav-link" onclick="confirmLogout()">
                    <i class="bi bi-box-arrow-right"></i>
                    <span class="label">Cerrar sesión</span>
                </a>



            </nav>

            <div id="toggle-btn" title="Fijar / Soltar">
                <i class="bi bi-pin-angle" id="pinIcon"></i>
            </div>
        </div>

        <div class="content">
            <h1>Panel principal</h1>
            <p>✅ El nombre y correo desaparecen al colapsar<br>
                ✅ Los submenús también se ocultan<br>
                ✅ Sidebar se expande al pasar el mouse o al fijar con el pin.</p>
        </div>


        <script src="../scriptMenu.js" type="text/javascript"></script>
        <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>

        <script>
                    function confirmLogout() {
                        Swal.fire({
                            title: '¿Cerrar sesión?',
                            text: "¿Estás seguro de que deseas salir del sistema?",
                            icon: 'warning',
                            showCancelButton: true,
                            confirmButtonColor: '#d33', // rojo profesional
                            cancelButtonColor: '#3085d6', // azul suave
                            confirmButtonText: 'Sí, salir',
                            cancelButtonText: 'Cancelar',
                            reverseButtons: true
                        }).then((result) => {
                            if (result.isConfirmed) {
                                // Redirige al servlet para cerrar sesión
                                window.location.href = '<%= request.getContextPath()%>/ServletSignOut';
                            }
                        })
                    }
        </script>
    </body>




</html>
