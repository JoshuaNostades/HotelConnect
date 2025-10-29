<%@page import="model.Trabajador"%>
<%@page import="impl.TrabajadorImpl"%>
<%@page import="java.util.ArrayList"%>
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

        <!-- jQuery -->
        <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>

        <!-- DataTables CSS y JS -->
        <link rel="stylesheet" href="https://cdn.datatables.net/1.13.7/css/dataTables.bootstrap5.min.css">
        <script src="https://cdn.datatables.net/1.13.7/js/jquery.dataTables.min.js"></script>
        <script src="https://cdn.datatables.net/1.13.7/js/dataTables.bootstrap5.min.js"></script>


        <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>


        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
        <style>
            body {
                background: #f5f7fa;
                font-family: 'Segoe UI', sans-serif;

            }

            /* Contenedor general */
            .container-etapas {
                display: flex;
                align-items: center;
                justify-content: center;
                gap: 25px;
                flex-wrap: nowrap;
            }

            /* Icono principal */
            .icon-trabajador {
                font-size: 3.5rem;
                color: #e0e0e0;
                cursor: pointer;
                transition: transform 0.3s ease;
            }

            .icon-trabajador:hover {
                transform: scale(1.1);
            }

            /* Cuadros */
            .cuadro {
                width: 300px;
                min-height: 220px;
                background: #ffffff;
                border-radius: 16px;
                padding: 20px;
                box-shadow: 0 6px 18px rgba(120,120,120,0.15);
                border: 1px solid #c9c9c9;
                opacity: 0.5;
                pointer-events: none;
                transition: all 0.4s ease;
            }

            .cuadro.active {
                opacity: 1;
                pointer-events: auto;
                border: 1px solid #ffffff;
                box-shadow: 0 6px 18px rgba(120,120,120,0.15);

                transform: translateY(-4px);
            }

            /* Header dentro de los cuadros */
            .cuadro h6 {
                text-align: center;
                font-weight: 600;
                color: #ffffff;
                background: #bababa;
                padding: 8px;
                border-radius: 8px;
                margin-bottom: 12px;
            }

            /* Inputs */
            .form-control, .form-select {
                border-radius: 10px;
                border: 1px solid #999999;
                transition: all 0.2s;
            }

            .form-control:focus, .form-select:focus {
                border-color: #878787;
                box-shadow: 0 0 6px rgba(13,110,253,0.25);
            }

            /* Flechas */
            .arrow {
                font-size: 2.5rem;
                color: #d1d5db;
                transition: color 0.3s ease, transform 0.3s ease;
            }

            .arrow.active {
                color: #6ce4ad;
                transform: scale(1.1);
            }

            /* Botón registrar */
            .btn-success {
                border-radius: 10px;
                font-weight: 500;
                padding: 6px 16px;
            }

            .titulo {
                font-weight: 700;
                color: #88898a;
            }
        </style>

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




               <a class="nav-link" href="<%= request.getContextPath()%>/vTrabajador/vListTrabajador.jsp"><i class="bi bi-people-fill"></i><span class="label">Trabajadores</span></a>
                <a class="nav-link" href="<%= request.getContextPath()%>/vHabitacion/vListHabitacion.jsp"><i class="bi bi-door-open-fill"></i><span class="label">Habitaciones</span></a>
                <a class="nav-link" href="<%= request.getContextPath()%>/vServicio/vListServicio.jsp"><i class="bi bi-tools"></i><span class="label">Servicios</span></a>
                <a class="nav-link" href="<%= request.getContextPath()%>/vConfiguracion/vListConfiguracion.jsp"><i class="bi bi-sliders"></i><span class="label">Configuracion</span></a>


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







            <div class="card shadow-sm">
                <div class="card-header bg-light text-white d-flex justify-content-between align-items-center">
                    <h4 class="mb-0 text-secondary">Gestion de trabajadores</h4>

                </div>







                <div class="card-body">


                    <div class="modal fade" id="modalRegistro" tabindex="-1" aria-labelledby="tituloModal" aria-hidden="true">
                        <div class="modal-dialog modal-xl modal-dialog-centered modal-dialog-scrollable">
                            <div class="modal-content border-0 shadow-lg">
                                <div class="modal-header bg-light text-secondary">
                                    <h5 class="modal-title d-flex align-items-center" id="tituloModal">
                                        <i class="bi bi-person-circle me-2"></i> Registro de empleado
                                    </h5>
                                    <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal" aria-label="Cerrar"></button>
                                </div>

                                <div class="modal-body">
                                    <form action="<%= request.getContextPath()%>/ServletTrabajador?action=add" method="post" autocomplete="off" class="p-2">


                                        <!-- Título e ícono -->
                                        <div class="text-center mb-4">

                                            <h5 class=" text-muted mb-0 text-secondary" >Complete las 3 etapas para terminar el proceso</h5>

                                        </div>

                                        <!-- Contenedor de etapas -->
                                        <div class="container-etapas">

                                            <!-- Etapa 1 -->
                                            <div id="etapa1" class="cuadro active">
                                                <h6>Etapa 1: Datos Principales</h6>
                                                <div class="mb-3">
                                                    <input type="text" class="form-control form-control-sm" placeholder="DNI" required>
                                                </div>
                                                <div class="mb-3">
                                                    <input type="text" class="form-control form-control-sm" placeholder="Nombre" required>
                                                </div>
                                                <div class="mb-3">
                                                    <input type="text" class="form-control form-control-sm" placeholder="Apellido" required>
                                                </div>
                                            </div>

                                            <i id="arrow1" class="bi bi-arrow-right-circle-fill arrow"></i>

                                            <!-- Etapa 2 -->
                                            <div id="etapa2" class="cuadro">
                                                <h6>Etapa 2: Acceso y Rol</h6>
                                                <div class="mb-3">
                                                    <input type="email" class="form-control form-control-sm" placeholder="Correo" required>
                                                </div>
                                                <div class="mb-3">
                                                    <input type="password" class="form-control form-control-sm" placeholder="Contraseña" required>
                                                </div>
                                                <div class="mb-3">
                                                    <select class="form-select form-select-sm" required>
                                                        <option value="">Seleccionar Rol</option>
                                                        <option value="Administrador">Administrador</option>
                                                        <option value="Recepcionista">Recepcionista</option>
                                                        <option value="Gerente">Gerente</option>
                                                    </select>
                                                </div>
                                            </div>

                                            <i id="arrow2" class="bi bi-arrow-right-circle-fill arrow"></i>

                                            <!-- Etapa 3 -->
                                            <div id="etapa3" class="cuadro">
                                                <h6>Etapa 3: Datos Extras</h6>
                                                <div class="mb-3">
                                                    <input type="text" class="form-control form-control-sm" placeholder="Fecha creación" value="<%= java.time.LocalDate.now()%>" readonly>
                                                </div>
                                                <div class="mb-3">
                                                    <input type="text" class="form-control form-control-sm" placeholder="Celular">
                                                </div>
                                                <div class="text-center mt-3">
                                                    <button class="btn btn-warning btn-md text-white">
                                                        <i class="bi bi-check-circle me-1"></i> Registrar
                                                    </button>

                                                </div>







                                            </div>
                                    </form>
                                </div>
                            </div>
                            <div class="modal-footer">
                                <button type="button" class="btn btn-secondary btn-sm" data-bs-dismiss="modal">Cerrar</button>
                            </div>
                        </div>


                    </div>

                </div>

                <!-- Contenedor general en una fila -->
                <div class="d-flex justify-content-between align-items-center mb-3">

                    <!-- Botón a la izquierda -->
                    <button type="button" class="btn btn-secondary btn-sm" data-bs-toggle="modal" data-bs-target="#modalRegistro">
                        <i class="bi bi-person-plus me-1"></i> Nuevo Trabajador
                    </button>

                    <!-- Input de búsqueda y filtros a la derecha -->
                    <div class="d-flex gap-2 align-items-center">
                        <input id="customSearch" type="text" class="form-control form-control-sm" placeholder="Buscar..." style="width: 180px;">
                        <button type="button" class="btn btn-outline-dark btn-sm d-flex align-items-center">
                            <i class="bi bi-calendar3 me-1"></i>
                        </button>
                        <button type="button" class="btn btn-outline-dark btn-sm d-flex align-items-center">
                            <i class="bi bi-person-badge me-1"></i>
                        </button>
                    </div>

                </div>



                <div class="table-responsive">

                    <table id="tablaTrabajadores" class="table table-bordered table-hover table-striped bg-white table-sm" style="width:100%;">
                        <thead class="table-white text-start">
                            <tr>
                                <th>DNI</th>
                                <th>Nombre</th>
                                <th>Apellido</th>
                                <th>Correo</th>
                                <th>Rol</th>
                                <th>Celular</th>
                                <th>Fecha de creación</th>
                                <th>Acciones</th>
                            </tr>
                        </thead>
                        <tbody>
                            <%

                                TrabajadorImpl dao = new TrabajadorImpl();
                                ArrayList<Trabajador> lista = (ArrayList<Trabajador>) dao.list();

                                if (lista != null && !lista.isEmpty()) {
                                    for (Trabajador t : lista) {
                            %>
                            <tr>
                                <td class="text-start"><%= t.getDniEmpleado()%></td>
                                <td class="text-start"><%= t.getNombre()%></td>
                                <td class="text-start"><%= t.getApellido()%></td>
                                <td class="text-start"><%= t.getCorreo()%></td>
                                <td class="text-start"><%= t.getRol()%></td>
                                <td class="text-start"><%= t.getCelular() != null ? t.getCelular() : "-"%></td>
                                <td class="text-start"><%= t.getFechaCreacion()%></td>
                                <td class="text-start">
                                    <!-- Botón Editar -->
                                    <button class="btn btn-warning btn-sm text-white">
                                        <i class="bi bi-pencil"></i>
                                    </button>

                                    <!-- Formulario para eliminar -->
                                    <form class="deleteForm" 
                                          action="<%= request.getContextPath()%>/ServletTrabajador?action=delete" 
                                          method="post" style="display:inline;">
                                        <input type="hidden" name="dni_empleado" value="<%= t.getDniEmpleado()%>">
                                        <button type="button" class="btn btn-danger btn-sm text-white deleteBtn">
                                            <i class="bi bi-trash"></i>
                                        </button>
                                    </form>
                                </td>
                            </tr>
                            <%
                                } // fin del for
                            } else {
                            %>
                            <tr>
                                <td colspan="8" class="text-start">No hay trabajadores registrados</td>
                            </tr>
                            <% }%>
                        </tbody>
                    </table>
                </div>

                <!-- Inicializar DataTables con paginación -->
                <script>
                    $(document).ready(function () {
                        var table = $('#tablaTrabajadores').DataTable({
                            "pageLength": 12,
                            "lengthChange": false,
                            "scrollY": "500px",
                            "scrollCollapse": true,
                            "paging": true,
                            "ordering": true,
                            "language": {
                                "search": "Buscar:",
                                "info": "Mostrando _START_ a _END_ de _TOTAL_ registros",
                                "paginate": {
                                    "first": "Primero",
                                    "last": "Último",
                                    "next": "Siguiente",
                                    "previous": "Anterior"
                                },
                                "emptyTable": "No hay datos disponibles"
                            },
                            "dom": 'rt<"bottom"ip><"clear">', // oculta el input default de búsqueda
                        });

                        // Conectar tu input personalizado
                        $('#customSearch').on('keyup', function () {
                            table.search(this.value).draw();
                        });
                    });
                </script>





            </div>
        </div>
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
    <script>
        document.addEventListener("DOMContentLoaded", function () {
            const deleteButtons = document.querySelectorAll(".deleteBtn");

            deleteButtons.forEach(btn => {
                btn.addEventListener("click", function () {
                    const form = this.closest("form"); // Obtener el formulario correspondiente
                    Swal.fire({
                        title: '¿Estás seguro?',
                        text: "¡No podrás revertir esto!",
                        icon: 'warning',
                        showCancelButton: true,
                        confirmButtonColor: '#d33',
                        cancelButtonColor: '#3085d6',
                        confirmButtonText: 'Sí, eliminar',
                        cancelButtonText: 'Cancelar'
                    }).then((result) => {
                        if (result.isConfirmed) {
                            form.submit(); // Envía el formulario si confirma
                        }
                    })
                });
            });
        });
    </script>


    <script>
        // Si quieres abrir el modal manualmente por JS:
        const modalRegistro = new bootstrap.Modal(document.getElementById('modalRegistro'), {
            keyboard: true
        });

        // Ejemplo: abrirlo desde JS
        // modalRegistro.show();
    </script>


    <script>
        const etapa1 = document.querySelector('#etapa1');
        const etapa2 = document.querySelector('#etapa2');
        const etapa3 = document.querySelector('#etapa3');
        const arrow1 = document.querySelector('#arrow1');
        const arrow2 = document.querySelector('#arrow2');

        function validarEtapa(etapa) {
            const inputs = etapa.querySelectorAll('input, select');
            return Array.from(inputs).every(i => i.value.trim() !== '');
        }

        // Etapa 1 → desbloquea Etapa 2
        etapa1.addEventListener('input', () => {
            if (validarEtapa(etapa1)) {
                arrow1.classList.add('active');
                etapa2.classList.add('active');
            } else {
                arrow1.classList.remove('active');
                etapa2.classList.remove('active');
                arrow2.classList.remove('active');
                etapa3.classList.remove('active');
            }
        });

        // Etapa 2 → desbloquea Etapa 3
        etapa2.addEventListener('input', () => {
            if (validarEtapa(etapa2)) {
                arrow2.classList.add('active');
                etapa3.classList.add('active');
            } else {
                arrow2.classList.remove('active');
                etapa3.classList.remove('active');
            }
        });
    </script>


</body>




</html>
