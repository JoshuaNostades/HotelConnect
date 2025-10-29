<%@page import="model.Habitacion"%>
<%@page import="impl.HabitacionImpl"%>
<%@page import="model.Reserva"%>
<%@page import="impl.ReservaImpl"%>
<%@page import="model.Cliente"%>
<%@page import="java.util.ArrayList"%>
<%@page import="impl.ClienteImpl"%>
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







            <div class="card shadow-sm">
                <div class="card-header bg-secondary text-white d-flex justify-content-between align-items-center">
                    <h4 class="mb-0">Gestion de reservas</h4>
                    <button class="btn btn-secondary" data-bs-toggle="modal" data-bs-target="#modalNuevoCliente">
                        <i class="bi bi-person-plus fs-4"></i>
                    </button>
                </div>







                <div class="card-body">

                    <form action="<%= request.getContextPath()%>/ServletReserva?action=add" method="post" autocomplete="off" class="p-2">

                        <!-- Primera fila: ID Reserva, DNI Cliente, ID Habitación -->
                        <div class="d-flex gap-2 mb-2">
                            <div class="input-group input-group-sm flex-fill">
                                <span class="input-group-text"><i class="bi bi-hash"></i></span>
                                <input type="text" class="form-control" name="id_reserva" placeholder="ID Reserva" required>
                            </div>

                            

                            
                       <div class="input-group input-group-sm flex-fill">
    <span class="input-group-text"><i class="bi bi-credit-card-2-front-fill"></i></span>
    <select class="form-select" name="dni_cliente" required>
        <option value="">Seleccione un cliente</option>
        <%
            ClienteImpl daoCliente = new ClienteImpl();
            java.util.List<Cliente> listaClientes = daoCliente.listarClientesBasico();

            if (listaClientes != null && !listaClientes.isEmpty()) {
                for (Cliente cli : listaClientes) {
        %>
                    <option value="<%= cli.getDniCliente() %>">
                        <%= cli.getDniCliente() %> - <%= cli.getNombre() %> <%= cli.getApellido() %>
                    </option>
        <%
                }
            } else {
        %>
            <option value="">No hay clientes registrados</option>
        <%
            }
        %>
    </select>
</div>


                            
                            
                            
<div class="input-group input-group-sm flex-fill">
    <span class="input-group-text"><i class="bi bi-door-open-fill"></i></span>
    <select class="form-select" name="id_habitacion" required>
        <option value="">Seleccione una habitación</option>
        <%
            HabitacionImpl daoHab = new HabitacionImpl();
            java.util.List<Habitacion> listaHab = daoHab.listarHabitaciones();

            if (listaHab != null && !listaHab.isEmpty()) {
                for (Habitacion h : listaHab) {
                    String colorTexto = "";
                    // Asignar color según estado
                    switch (h.getEstado()) {
                        case "Ocupada":
                            colorTexto = "color: #dc3545; font-weight: 600;"; // rojo pastel
                            break;
                        case "Mantenimiento":
                            colorTexto = "color: #ffc107; font-weight: 600;"; // amarillo pastel
                            break;
                        default:
                            colorTexto = "color: #198754; font-weight: 600;"; // verde pastel (disponible)
                            break;
                    }
        %>
                    <option value="<%= h.getIdHabitacion() %>" style="<%= colorTexto %>">
                        <%= h.getIdHabitacion() %> - Habitación <%= h.getNumero() %> |
                        <%= h.getTipo() %> | Piso <%= h.getPiso() %> |
                        <%= h.getEstado() %> | $<%= h.getPrecio() %>
                    </option>
        <%
                }
            } else {
        %>
            <option value="">No hay habitaciones registradas</option>
        <%
            }
        %>
    </select>
</div>



                        </div>

                        <!-- Segunda fila: Fecha Entrada, Fecha Salida, Número Personas -->
                        <div class="d-flex gap-2 mb-2">
                            <div class="input-group input-group-sm flex-fill">
                                <span class="input-group-text"><i class="bi bi-calendar-check-fill"></i></span>
                                <input type="date" class="form-control" name="fecha_entrada" required>
                            </div>

                            <div class="input-group input-group-sm flex-fill">
                                <span class="input-group-text"><i class="bi bi-calendar-x-fill"></i></span>
                                <input type="date" class="form-control" name="fecha_salida" required>
                            </div>

                            <div class="input-group input-group-sm flex-fill">
                                <span class="input-group-text"><i class="bi bi-people-fill"></i></span>
                                <input type="number" class="form-control" name="numero_personas" placeholder="Número de personas" min="1">
                            </div>
                        </div>

                        <!-- Tercera fila: Comentarios, Estado, Fecha Reserva -->
                        <div class="d-flex gap-2 mb-2">
                            <div class="input-group input-group-sm flex-fill">
                                <span class="input-group-text"><i class="bi bi-chat-left-text-fill"></i></span>
                                <input type="text" class="form-control" name="comentarios" placeholder="Comentarios">
                            </div>

                            <div class="input-group input-group-sm flex-fill">
                                <span class="input-group-text"><i class="bi bi-card-checklist"></i></span>
                                <select class="form-control" name="estado">
                                    <option value="Pendiente" selected>Pendiente</option>
                                    <option value="Confirmada">Confirmada</option>
                                    <option value="Cancelada">Cancelada</option>
                                    <option value="Finalizada">Finalizada</option>
                                </select>
                            </div>

                            <div class="input-group input-group-sm flex-fill">
                                <span class="input-group-text"><i class="bi bi-calendar-fill"></i></span>
                                <input type="text" class="form-control" name="fecha_reserva" value="<%= java.time.LocalDate.now()%>" readonly>
                            </div>
                        </div>

                        <!-- Fila de botones -->
                        <div class="d-flex gap-2 mt-2 justify-content-between align-items-center">
                            <div class="d-flex gap-2">
                                <button type="submit" class="btn btn-success btn-sm d-flex align-items-center">
                                    <i class="bi bi-plus-circle me-1 text-white"></i> Registrar
                                </button>
                                <button type="reset" class="btn btn-secondary btn-sm d-flex align-items-center">
                                    <i class="bi bi-x-circle me-1 text-white"></i> Limpiar
                                </button>
                            </div>
                        </div>

                    </form>




                    <div class="table-responsive">
                        <table id="tablaReservas" class="table table-bordered table-hover table-striped bg-white table-sm" style="width:100%;">
                            <thead class="table-white text-start">
                                <tr>
                                    <th>ID Reserva</th>
                                    <th>DNI Cliente</th>
                                    <th>ID Habitación</th>
                                    <th>Fecha Entrada</th>
                                    <th>Fecha Salida</th>
                                    <th>N° Personas</th>
                                    <th>Comentarios</th>
                                    <th>Estado</th>
                                    <th>Fecha Reserva</th>
                                    <th>Acciones</th>
                                </tr>
                            </thead>
                            <tbody>
                                <%
                                    ReservaImpl dao = new ReservaImpl();
                                    ArrayList<Reserva> lista = (ArrayList<Reserva>) dao.getAllReservas();
                                    if (lista != null && !lista.isEmpty()) {
                                        for (Reserva r : lista) {
                                %>
                                <tr>
                                    <td class="text-start"><%= r.getIdReserva()%></td>
                                    <td class="text-start"><%= r.getDniCliente()%></td>
                                    <td class="text-start"><%= r.getIdHabitacion()%></td>
                                    <td class="text-start"><%= r.getFechaEntrada()%></td>
                                    <td class="text-start"><%= r.getFechaSalida()%></td>
                                    <td class="text-start"><%= r.getNumeroPersonas() != null ? r.getNumeroPersonas() : ""%></td>
                                    <td class="text-start"><%= r.getComentarios() != null ? r.getComentarios() : ""%></td>
                                    <td class="text-start"><%= r.getEstado()%></td>
                                    <td class="text-start"><%= r.getFechaReserva()%></td>
                                    <td class="text-start">
                                        <button class="btn btn-warning btn-sm text-white"><i class="bi bi-pencil"></i></button>

                                        <form class="deleteForm" action="<%= request.getContextPath()%>/ServletReserva?action=delete" method="post" style="display:inline;">
                                            <input type="hidden" name="id_reserva" value="<%= r.getIdReserva()%>">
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
                                    <td colspan="10" class="text-start">No hay reservas registradas</td>
                                </tr>
                                <% }%>
                            </tbody>
                        </table>

                    </div>

                    <!-- Inicializar DataTables con paginación -->
                    <script>
                        $(document).ready(function () {
                            var table = $('#tablaClientes').DataTable({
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




    </body>




</html>
