
<%@page import="java.sql.PreparedStatement"%>
<%@page import="java.util.Map"%>
<%@page import="java.util.HashMap"%>
<%@page import="java.util.HashMap"%>
<%@page import="java.util.List"%>
<%@page import="java.sql.Connection"%>
<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.DatabaseMetaData"%>
<%@page import="cnn.ConexionAWS"%>
<%@page import="java.util.Set"%>
<%@page import="java.util.HashSet"%>
<%@page import="model.Habitacion"%>
<%@page import="impl.HabitacionImpl"%>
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
                <div class="card-header bg-secondary text-white d-flex justify-content-between align-items-center">
                    <h4 class="mb-0">Gestion de habitaciones</h4>
                    <button class="btn btn-secondary" data-bs-toggle="modal" data-bs-target="#modalNuevoCliente">
                        <i class="bi bi-person-plus fs-4"></i>
                    </button>
                </div>







                <div class="card-body">

                    <form action="<%= request.getContextPath()%>/ServletHabitacion?action=add" method="post" autocomplete="off" class="p-2">

                        <!-- Primera fila: ID, Número, Tipo, Precio -->
                        <div class="d-flex gap-2 mb-2">
                            <div class="input-group input-group-sm flex-fill">
                                <span class="input-group-text"><i class="bi bi-key-fill"></i></span>
                                <input type="text" class="form-control" name="id_habitacion" placeholder="ID Habitación" required>
                            </div>

                            <div class="input-group input-group-sm flex-fill">
                                <span class="input-group-text"><i class="bi bi-hash"></i></span>
                                <input type="text" class="form-control" name="numero" placeholder="Número" required>
                            </div>

                            <div class="input-group input-group-sm flex-fill">
                                <span class="input-group-text"><i class="bi bi-door-closed-fill"></i></span>
                                <select class="form-select" name="tipo" required>
                                    <option value="">Seleccionar Tipo</option>
                                    <option value="Individual">Individual</option>
                                    <option value="Doble">Doble</option>
                                    <option value="Suite">Suite</option>
                                    <option value="Familiar">Familiar</option>
                                </select>
                            </div>

                            <div class="input-group input-group-sm flex-fill">
                                <span class="input-group-text"><i class="bi bi-cash-stack"></i></span>
                                <input type="number" step="0.01" class="form-control" name="precio" placeholder="Precio" required>
                            </div>
                        </div>

                        <div class="input-group input-group-sm" style="flex: 1 1 0;">
                            <span class="input-group-text"><i class="bi bi-card-text"></i></span>
                            <input type="text" class="form-control" name="descripcion" placeholder="Descripción">
                        </div>


                        <!-- Segunda fila: Estado y Descripción -->
                        <div class="d-flex gap-2 mb-2 mt-2">
                            <div class="input-group input-group-sm" style="flex: 1 1 0;">
                                <span class="input-group-text"><i class="bi bi-clipboard-check-fill"></i></span>
                                <select class="form-select" name="estado" required>
                                    <option value="Disponible">Disponible</option>
                                    <option value="Ocupada">Ocupada</option>
                                    <option value="Mantenimiento">Mantenimiento</option>
                                </select>
                            </div>



                            <div class="input-group input-group-sm" style="flex: 1 1 0;">
                                <span class="input-group-text"><i class="bi bi-building"></i></span>
                                <input type="number" class="form-control" name="piso" placeholder="Piso" min="1" step="1" value="1" required>
                            </div>


                            <!-- Espacio vacío -->
                            <div style="flex: 1;"></div>
                            <div style="flex: 1;"></div>
                            <div style="flex: 1;"></div>
                        </div>





                        <!-- Fila de botones y búsqueda/filtros -->
                        <div class="d-flex gap-2 mt-2 justify-content-between align-items-center">
                            <!-- Botones principales -->
                            <div class="d-flex gap-2">

                            </div>





                            <div class="d-flex flex-column align-items-end">
                                <!-- Botones -->
                                <div class="d-flex gap-2 align-items-center mb-2">
                                    <button type="submit" class="btn btn-success btn-sm d-flex align-items-center">
                                        <i class="bi bi-plus-circle me-1 text-white"></i> Registrar
                                    </button>
                                    <button type="reset" class="btn btn-secondary btn-sm d-flex align-items-center">
                                        <i class="bi bi-x-circle me-1 text-white"></i> Limpiar
                                    </button>
                                </div>

                                <!-- Input de búsqueda debajo de los botones -->
                                <div class="d-flex gap-2 align-items-center">
                                    <input id="customSearchHabitacion" type="text" class="form-control form-control-sm" placeholder="Buscar..." style="width: 180px;">
                                </div>
                            </div>



                        </div>




                        <%
                            Connection con = null;
                            ResultSet rs = null;
                            try {
                                con = ConexionAWS.getConnection(); // tu clase de conexión
                                DatabaseMetaData meta = con.getMetaData();
                                rs = meta.getColumns(null, null, "habitacion", null); // tabla habitacion
                                int totalColumnas = 1;
                                while (rs.next()) {
                                    totalColumnas++;
                                }
                        %>
                        <div id="totalColumnas" style="background-color: #d6acc9; color: white; padding: 10px 16px; border-radius: 8px; display: inline-block; font-weight: 600; margin-top: 10px;">
                            Total de columnas: <%= totalColumnas%>
                        </div>
                        <%
                            } catch (Exception e) {
                                e.printStackTrace();
                            } finally {
                                if (rs != null) {
                                    rs.close();
                                }
                                if (con != null) {
                                    con.close();
                                }
                            }
                        %>


                        <%
                            HabitacionImpl daos = new HabitacionImpl();
                            ArrayList<Habitacion> listas = (ArrayList<Habitacion>) daos.listarTodos();

                            // Usar un Set para contar los tipos únicos
                            Set<String> tiposUnicos = new HashSet<>();
                            for (Habitacion h : listas) {
                                tiposUnicos.add(h.getTipo());
                            }
                        %>




                        <%
                            HabitacionImpl daoss = new HabitacionImpl();
                            List<Habitacion> listaHabitaciones = daoss.listarTodos();

                            // Crear un mapa de piso -> cantidad
                            Map<Integer, Integer> pisos = new HashMap<>();
                            for (Habitacion h : listaHabitaciones) {
                                int piso = h.getPiso();
                                pisos.put(piso, pisos.getOrDefault(piso, 0) + 1);
                            }
                        %>


                        <div id="totalTipos" style="background-color: #acd6b9; color: white; padding: 10px 16px; border-radius: 8px; display: inline-block; font-weight: 600; margin-top: 10px;">
                            Total tipos de habitacion : <%= tiposUnicos.size()%>
                        </div>





                        <%
                            HabitacionImpl impl = new HabitacionImpl();
                            List<HabitacionImpl.PisoInfo> listaPisos = impl.obtenerHabitacionesPorPiso();
                        %>



                        <% if (listaPisos.isEmpty()) { %>
                        <div class="alert alert-warning text-center mt-3">No hay habitaciones registradas.</div>
                        <% } else {
                            for (HabitacionImpl.PisoInfo piso : listaPisos) {%>
                        <div style="background-color: #6c757d; color: white; padding: 10px 16px; border-radius: 8px; display: inline-block; font-weight: 600; margin-top: 10px;">
                            Piso <%= piso.getPiso()%>: <%= piso.getTotalHabitaciones()%> habitaciones
                        </div>
                        <%  }
                            }
                        %>


                        <%@ page import="java.sql.*, java.util.*" %>


                        <%
                            HabitacionImpl dao1 = new HabitacionImpl();

                            int totalDisponible = dao1.contarPorEstado("Disponible");
                            int totalOcupada = dao1.contarPorEstado("Ocupada");
                            int totalMantenimiento = dao1.contarPorEstado("Mantenimiento");
                        %>

                        <div class="d-flex gap-2 mt-3">
                            <!-- Disponible -->
                            <div style="background-color: #b0e4ff; color: #333; padding: 10px 16px; border-radius: 8px; font-weight: 600;" class="text-white">
                                Disponible: <%= totalDisponible%>
                            </div>

                            <!-- Ocupada -->
                            <div style="background-color: #ffd6a5; color: #333; padding: 10px 16px; border-radius: 8px; font-weight: 600;" class="text-white">
                                Ocupada: <%= totalOcupada%>
                            </div>

                            <!-- Mantenimiento -->
                            <div style="background-color: #b0bdff; color: #333; padding: 10px 16px; border-radius: 8px; font-weight: 600;" class="text-white">
                                Mantenimiento: <%= totalMantenimiento%>
                            </div>
                        </div>









                        <script>
                            // Obtener tabla y contar columnas
                            const tabla = document.getElementById('tablaHabitaciones');
                            const totalCols = tabla.tHead.rows[0].cells.length; // cuentas los <th> del primer <tr>

                            // Mostrar el número en el div
                            document.getElementById('totalColumnas').textContent = 'Total de columnas: ' + totalCols;
                        </script>






                    </form>





                    <div class="table-responsive">
                        <table id="tablaHabitaciones" class="table table-bordered table-hover table-striped bg-white table-sm" style="width:100%;">
                            <thead class="table-white text-start">
                                <tr>
                                    <th>ID Habitación</th>
                                    <th>Piso</th>
                                    <th>Número</th>
                                    <th>Tipo</th>
                                    <th>Precio</th>
                                    <th>Estado</th>
                                    <th>Descripción</th>
                                    <th>Acciones</th>
                                </tr>
                            </thead>
                            <tbody>
                                <%
                                    HabitacionImpl dao = new HabitacionImpl();
                                    ArrayList<Habitacion> lista = (ArrayList<Habitacion>) dao.listarTodos();
                                    if (lista != null && !lista.isEmpty()) {
                                        for (Habitacion h : lista) {
                                %>
                                <tr>
                                    <td class="text-start"><%= h.getIdHabitacion()%></td>
                                    <td class="text-start"><%= h.getPiso()%></td>
                                    <td class="text-start"><%= h.getNumero()%></td>
                                    <td class="text-start"><%= h.getTipo()%></td>
                                    <td class="text-start"><%= h.getPrecio()%></td>
                                    <td class="text-start"><%= h.getEstado()%></td>
                                    <td class="text-start"><%= h.getDescripcion()%></td>
                                    <td class="text-start">
                                        <button class="btn btn-warning btn-sm text-white">
                                            <i class="bi bi-pencil"></i>
                                        </button>

                                        <form class="deleteForm" action="<%= request.getContextPath()%>/ServletHabitacion?action=delete" method="post" style="display:inline;">
                                            <input type="hidden" name="id_habitacion" value="<%= h.getIdHabitacion()%>">
                                            <button type="button" class="btn btn-danger btn-sm text-white deleteBtn">
                                                <i class="bi bi-trash"></i>
                                            </button>
                                        </form>
                                    </td>
                                </tr>
                                <%
                                    }
                                } else {
                                %>
                                <tr>
                                    <td colspan="8" class="text-start">No hay habitaciones registradas</td>
                                </tr>
                                <% }%>






                            </tbody>
                        </table>
                    </div>


                    <!-- Inicializar DataTables con paginación -->
                    <script>
                        $(document).ready(function () {
                            var table = $('#tablaHabitaciones').DataTable({
                                "pageLength": 12,
                                "lengthChange": false,
                                "scrollY": "400px",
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




    </body>




</html>
