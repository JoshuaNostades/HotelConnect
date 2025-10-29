<%@page import="model.Servicio"%>
<%@page import="impl.ServicioImpl"%>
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
                    <h4 class="mb-0 text-secondary">Gestion de servicios</h4>

                </div>







                <div class="card-body">


                    <div class="modal fade" id="modalRegistro" tabindex="-1" aria-labelledby="tituloModal" aria-hidden="true">
                        <div class="modal-dialog modal-xl modal-dialog-centered modal-dialog-scrollable">
                            <div class="modal-content border-0 shadow-lg">
                                <div class="modal-header bg-light text-secondary">
                                    <h5 class="modal-title d-flex align-items-center" id="tituloModal">
                                        <i class="bi bi-person-circle me-2"></i> Registro de servicios extra
                                    </h5>
                                    <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal" aria-label="Cerrar"></button>
                                </div>

                                <div class="modal-body">
                                    <form action="<%= request.getContextPath()%>/ServletServicio?action=add" method="post" autocomplete="off" class="p-2">

                                        <!-- Título e ícono -->
                                        <div class="text-center mb-4">
                                            <h5 class="text-muted mb-0 text-secondary">Complete las 2 etapas para registrar un servicio extra</h5>
                                        </div>

                                        <!-- Contenedor de etapas -->
                                        <div class="container-etapas">

                                            <!-- Etapa 1 -->
                                            <div id="etapa1" class="cuadro active">
                                                <h6>Etapa 1: Información Principal</h6>
                                                <div class="mb-3">
                                                    <input type="text" class="form-control form-control-sm" name="id_servicio" placeholder="ID Servicio" required>
                                                </div>
                                                <div class="mb-3">
                                                    <input type="text" class="form-control form-control-sm" name="nombre" placeholder="Nombre del servicio" required>
                                                </div>


                                                <div class="mb-3">
                                                    <select class="form-select form-select-sm" name="categoria" required>
                                                        <option value="">Seleccionar categoría</option>
                                                        <option value="Alimentación">Alimentación</option>
                                                        <option value="Bienestar / Spa">Bienestar / Spa</option>
                                                        <option value="Transporte">Transporte</option>
                                                        <option value="Entretenimiento / Recreación">Entretenimiento / Recreación</option>
                                                        <option value="Limpieza / Lavandería">Limpieza / Lavandería</option>
                                                        <option value="Tecnología / Negocios">Tecnología / Negocios</option>
                                                        <option value="Otro">Otro</option>
                                                    </select>
                                                </div>


                                                <div class="mb-3">
                                                    <textarea class="form-control form-control-sm" name="descripcion" placeholder="Descripción" rows="2"></textarea>
                                                </div>
                                            </div>

                                            <i id="arrow1" class="bi bi-arrow-right-circle-fill arrow"></i>

                                            <!-- Etapa 2 -->
                                            <div id="etapa2" class="cuadro">
                                                <h6>Etapa 2: Precio y Disponibilidad</h6>
                                                <div class="mb-3">
                                                    <input type="number" step="0.01" class="form-control form-control-sm" name="precio" placeholder="Precio">
                                                </div>
                                                <div class="mb-3">
                                                    <select class="form-select form-select-sm" name="disponible" required>
                                                        <option value="1">Disponible</option>
                                                        <option value="0">No disponible</option>
                                                    </select>
                                                </div>

                                                <div class="text-center mt-3">
                                                    <button type="submit" class="btn btn-warning btn-md text-white">
                                                        <i class="bi bi-check-circle me-1"></i> Registrar
                                                    </button>
                                                </div>
                                            </div>

                                        </div>
                                    </form>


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
                        <div class="d-flex gap-2 mb-2">
                            <!-- Primer botón -->
                            <button type="button" class="btn btn-secondary btn-sm" data-bs-toggle="modal" data-bs-target="#modalRegistro">
                                <i class="bi bi-person-plus me-1"></i> Nuevo Servicio
                            </button>

                            <!-- Segundo botón -->
                            <button type="button" class="btn btn-info btn-sm text-white" id="btnVistaPrevia">
                                <i class="bi bi-download me-1"></i> Cambiar modo presentacion
                            </button>
                        </div>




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



                    <div class="table-responsive" id="tablaHabitaciones_wrapper">

                        <table id="tablaServicios" class="table table-bordered table-hover table-striped bg-white table-sm" style="width:100%;">
                            <thead class="table-white text-start">
                                <tr>
                                    <th>ID Servicio</th>
                                    <th>Nombre</th>
                                    <th>Descripción</th>
                                    <th>Precio</th>
                                    <th>Disponible</th>
                                    <th>Categoria</th>
                                    <th>Acciones</th>
                                </tr>
                            </thead>
                            <tbody>
                                <%
                                    ServicioImpl dao = new ServicioImpl();
                                    ArrayList<Servicio> lista = (ArrayList<Servicio>) dao.listarTodos();

                                    if (lista != null && !lista.isEmpty()) {
                                        for (Servicio s : lista) {
                                %>
                                <tr>
                                    <td class="text-start"><%= s.getIdServicio()%></td>
                                    <td class="text-start"><%= s.getNombre()%></td>
                                    <td class="text-start"><%= s.getDescripcion() != null ? s.getDescripcion() : "-"%></td>
                                    <td class="text-start"><%= s.getPrecio()%></td>
                                    <td class="text-start"><%= s.isDisponible() ? "Sí" : "No"%></td>
                                    <td class="text-start"><%= s.getCategoria()%></td>
                                    <td class="text-start">
                                        <!-- Botón Editar -->
                                        <button class="btn btn-warning btn-sm text-white">
                                            <i class="bi bi-pencil"></i>
                                        </button>

                                        <!-- Formulario para eliminar -->
                                        <form class="deleteForm" 
                                              action="<%= request.getContextPath()%>/ServletServicio?action=delete" 
                                              method="post" style="display:inline;">
                                            <input type="hidden" name="id_servicio" value="<%= s.getIdServicio()%>">
                                            <button type="button" class="btn btn-danger btn-sm text-white deleteBtn">
                                                <i class="bi bi-trash"></i>
                                            </button>
                                        </form>
                                    </td>
                                </tr>
                                <%
                                    } // fin for
                                } else {
                                %>
                                <tr>
                                    <td colspan="6" class="text-start">No hay servicios registrados</td>
                                </tr>
                                <% }%>
                            </tbody>
                        </table>
</div>
                            
                            
                            
                            
                            
                      <div id="gridServicios" class="container d-none my-3">
    <div class="row row-cols-1 row-cols-md-3 row-cols-lg-6 g-3 justify-content-center text-center">
        <% if (lista != null && !lista.isEmpty()) {
            for (Servicio s : lista) {
                String icono = "";
                String colorFondo = "";

                switch (s.getCategoria()) {
                    case "Alimentación":
                        icono = "bi-cup-fill";
                        colorFondo = "#FFD3B6"; // naranja pastel
                        break;
                    case "Bienestar / Spa":
                        icono = "bi-heart-fill";
                        colorFondo = "#FFAAA5"; // rosa pastel
                        break;
                    case "Transporte":
                        icono = "bi-car-front-fill";
                        colorFondo = "#A8E6CF"; // verde pastel
                        break;
                    case "Entretenimiento / Recreación":
                        icono = "bi-controller";
                        colorFondo = "#FFD3D3"; // rojo pastel
                        break;
                    case "Limpieza / Lavandería":
                        icono = "bi-bucket-fill";
                        colorFondo = "#FFF5BA"; // amarillo pastel
                        break;
                    case "Tecnología / Negocios":
                        icono = "bi-laptop-fill";
                        colorFondo = "#D6ACFF"; // morado pastel
                        break;
                    default:
                        icono = "bi-star-fill";
                        colorFondo = "#E0E0E0"; // gris
                        break;
                }
        %>
        <div class="col d-flex">
            <div class="card text-center shadow-sm flex-fill h-100">
                <div class="card-body d-flex flex-column justify-content-center align-items-center">
                    <div style="background-color: <%= colorFondo %>; width: 50px; height: 50px; border-radius: 50%; display:flex; justify-content:center; align-items:center; margin-bottom: 10px;">
                        <i class="bi <%= icono %>" style="font-size: 35px; color: white;"></i>
                    </div>
                    <h6 class="card-title"><%= s.getNombre() %></h6>
                    <p class="card-text" style="font-size: 0.8rem;"><%= s.getDescripcion() %></p>
                    <p class="card-text fw-bold">$<%= s.getPrecio() %></p>
                </div>
            </div>
        </div>
        <% } // fin for
        } else { %>
        <div class="col-12">
            <p class="text-center text-muted">No hay servicios registrados</p>
        </div>
        <% } %>
    </div>
</div>



                        <script>
                            const btn = document.getElementById("btnVistaPrevia");
                            const tabla = document.getElementById("tablaServicios");
                            const grid = document.getElementById("gridServicios");

                          
                            
                            
                            // Toggle tabla/grid
$('#btnVistaPrevia').click(function() {
    $('#tablaHabitaciones_wrapper').toggle(); // Contenedor de DataTables
    $('#gridServicios').toggleClass('d-none'); // tu grid
});

                        </script>

                    

                    <!-- Inicializar DataTables con paginación -->
                    <script>
                        $(document).ready(function () {
                            var table = $('#tablaServicios').DataTable({
                                "pageLength": 15,
                                "lengthChange": false,
                                "scrollY": "650px",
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
