package org.apache.jsp.vHabitacion;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.PreparedStatement;
import java.util.Map;
import java.util.HashMap;
import java.util.HashMap;
import java.util.List;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.DatabaseMetaData;
import cnn.ConexionAWS;
import java.util.Set;
import java.util.HashSet;
import model.Habitacion;
import impl.HabitacionImpl;
import java.util.ArrayList;
import java.sql.*;
import java.util.*;

public final class vListHabitacion_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html; charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html lang=\"es\">\n");
      out.write("    <head>\n");
      out.write("        <meta charset=\"UTF-8\" />\n");
      out.write("        <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\" />\n");
      out.write("        <title>Panel Principal</title>\n");
      out.write("\n");
      out.write("        <!-- Bootstrap -->\n");
      out.write("        <link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css\" rel=\"stylesheet\">\n");
      out.write("        <script src=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js\"></script>\n");
      out.write("\n");
      out.write("        <!-- Bootstrap Icons -->\n");
      out.write("        <link rel=\"stylesheet\" href=\"https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css\">\n");
      out.write("\n");
      out.write("        <link href=\"../styleMenu.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("\n");
      out.write("        <!-- jQuery -->\n");
      out.write("        <script src=\"https://code.jquery.com/jquery-3.7.1.min.js\"></script>\n");
      out.write("\n");
      out.write("        <!-- DataTables CSS y JS -->\n");
      out.write("        <link rel=\"stylesheet\" href=\"https://cdn.datatables.net/1.13.7/css/dataTables.bootstrap5.min.css\">\n");
      out.write("        <script src=\"https://cdn.datatables.net/1.13.7/js/jquery.dataTables.min.js\"></script>\n");
      out.write("        <script src=\"https://cdn.datatables.net/1.13.7/js/dataTables.bootstrap5.min.js\"></script>\n");
      out.write("\n");
      out.write("\n");
      out.write("        <script src=\"https://cdn.jsdelivr.net/npm/sweetalert2@11\"></script>\n");
      out.write("\n");
      out.write("\n");
      out.write("        <link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css\" rel=\"stylesheet\">\n");
      out.write("        <script src=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js\"></script>\n");
      out.write("\n");
      out.write("        <!-- Bootstrap Icons -->\n");
      out.write("        <link rel=\"stylesheet\" href=\"https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css\">\n");
      out.write("\n");
      out.write("        <link href=\"../styleMenu.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("\n");
      out.write("        <!-- jQuery -->\n");
      out.write("        <script src=\"https://code.jquery.com/jquery-3.7.1.min.js\"></script>\n");
      out.write("\n");
      out.write("        <!-- DataTables CSS y JS -->\n");
      out.write("        <link rel=\"stylesheet\" href=\"https://cdn.datatables.net/1.13.7/css/dataTables.bootstrap5.min.css\">\n");
      out.write("        <script src=\"https://cdn.datatables.net/1.13.7/js/jquery.dataTables.min.js\"></script>\n");
      out.write("        <script src=\"https://cdn.datatables.net/1.13.7/js/dataTables.bootstrap5.min.js\"></script>\n");
      out.write("\n");
      out.write("\n");
      out.write("        <script src=\"https://cdn.jsdelivr.net/npm/sweetalert2@11\"></script>\n");
      out.write("\n");
      out.write("\n");
      out.write("    </head>\n");
      out.write("\n");
      out.write("    <body class=\"bg-light\">\n");
      out.write("        <div id=\"sidebar\" class=\"shadow\">\n");
      out.write("            <div class=\"profile-section\">\n");
      out.write("                <img src=\"https://i.pravatar.cc/100\" alt=\"Avatar\">\n");
      out.write("                <div class=\"profile-info\">\n");
      out.write("                    <h6>John Doe</h6>\n");
      out.write("                    <small>usuario</small>\n");
      out.write("                    <small>john@example.com</small>\n");
      out.write("                </div>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <!-- NAV -->\n");
      out.write("            <nav class=\"sidebar-nav nav flex-column px-1\" id=\"sidebarNav\">\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("                <a class=\"nav-link\" href=\"");
      out.print( request.getContextPath());
      out.write("/vTrabajador/vListTrabajador.jsp\"><i class=\"bi bi-people-fill\"></i><span class=\"label\">Trabajadores</span></a>\n");
      out.write("                <a class=\"nav-link\" href=\"");
      out.print( request.getContextPath());
      out.write("/vHabitacion/vListHabitacion.jsp\"><i class=\"bi bi-door-open-fill\"></i><span class=\"label\">Habitaciones</span></a>\n");
      out.write("                <a class=\"nav-link\" href=\"#\"><i class=\"bi bi-tools\"></i><span class=\"label\">Servicios</span></a>\n");
      out.write("                <a class=\"nav-link\" href=\"#\"><i class=\"bi bi-sliders\"></i><span class=\"label\">Configuracion</span></a>\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("                <a href=\"#\" class=\"nav-link\" onclick=\"confirmLogout()\">\n");
      out.write("                    <i class=\"bi bi-box-arrow-right\"></i>\n");
      out.write("                    <span class=\"label\">Cerrar sesión</span>\n");
      out.write("                </a>\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("            </nav>\n");
      out.write("\n");
      out.write("            <div id=\"toggle-btn\" title=\"Fijar / Soltar\">\n");
      out.write("                <i class=\"bi bi-pin-angle\" id=\"pinIcon\"></i>\n");
      out.write("            </div>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("        <div class=\"content\">\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("            <div class=\"card shadow-sm\">\n");
      out.write("                <div class=\"card-header bg-secondary text-white d-flex justify-content-between align-items-center\">\n");
      out.write("                    <h4 class=\"mb-0\">Gestion de habitaciones</h4>\n");
      out.write("                    <button class=\"btn btn-secondary\" data-bs-toggle=\"modal\" data-bs-target=\"#modalNuevoCliente\">\n");
      out.write("                        <i class=\"bi bi-person-plus fs-4\"></i>\n");
      out.write("                    </button>\n");
      out.write("                </div>\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("                <div class=\"card-body\">\n");
      out.write("\n");
      out.write("                    <form action=\"");
      out.print( request.getContextPath());
      out.write("/ServletHabitacion?action=add\" method=\"post\" autocomplete=\"off\" class=\"p-2\">\n");
      out.write("\n");
      out.write("                        <!-- Primera fila: ID, Número, Tipo, Precio -->\n");
      out.write("                        <div class=\"d-flex gap-2 mb-2\">\n");
      out.write("                            <div class=\"input-group input-group-sm flex-fill\">\n");
      out.write("                                <span class=\"input-group-text\"><i class=\"bi bi-key-fill\"></i></span>\n");
      out.write("                                <input type=\"text\" class=\"form-control\" name=\"id_habitacion\" placeholder=\"ID Habitación\" required>\n");
      out.write("                            </div>\n");
      out.write("\n");
      out.write("                            <div class=\"input-group input-group-sm flex-fill\">\n");
      out.write("                                <span class=\"input-group-text\"><i class=\"bi bi-hash\"></i></span>\n");
      out.write("                                <input type=\"text\" class=\"form-control\" name=\"numero\" placeholder=\"Número\" required>\n");
      out.write("                            </div>\n");
      out.write("\n");
      out.write("                            <div class=\"input-group input-group-sm flex-fill\">\n");
      out.write("                                <span class=\"input-group-text\"><i class=\"bi bi-door-closed-fill\"></i></span>\n");
      out.write("                                <select class=\"form-select\" name=\"tipo\" required>\n");
      out.write("                                    <option value=\"\">Seleccionar Tipo</option>\n");
      out.write("                                    <option value=\"Individual\">Individual</option>\n");
      out.write("                                    <option value=\"Doble\">Doble</option>\n");
      out.write("                                    <option value=\"Suite\">Suite</option>\n");
      out.write("                                    <option value=\"Familiar\">Familiar</option>\n");
      out.write("                                </select>\n");
      out.write("                            </div>\n");
      out.write("\n");
      out.write("                            <div class=\"input-group input-group-sm flex-fill\">\n");
      out.write("                                <span class=\"input-group-text\"><i class=\"bi bi-cash-stack\"></i></span>\n");
      out.write("                                <input type=\"number\" step=\"0.01\" class=\"form-control\" name=\"precio\" placeholder=\"Precio\" required>\n");
      out.write("                            </div>\n");
      out.write("                        </div>\n");
      out.write("\n");
      out.write("                        <div class=\"input-group input-group-sm\" style=\"flex: 1 1 0;\">\n");
      out.write("                            <span class=\"input-group-text\"><i class=\"bi bi-card-text\"></i></span>\n");
      out.write("                            <input type=\"text\" class=\"form-control\" name=\"descripcion\" placeholder=\"Descripción\">\n");
      out.write("                        </div>\n");
      out.write("\n");
      out.write("\n");
      out.write("                        <!-- Segunda fila: Estado y Descripción -->\n");
      out.write("                        <div class=\"d-flex gap-2 mb-2 mt-2\">\n");
      out.write("                            <div class=\"input-group input-group-sm\" style=\"flex: 1 1 0;\">\n");
      out.write("                                <span class=\"input-group-text\"><i class=\"bi bi-clipboard-check-fill\"></i></span>\n");
      out.write("                                <select class=\"form-select\" name=\"estado\" required>\n");
      out.write("                                    <option value=\"Disponible\">Disponible</option>\n");
      out.write("                                    <option value=\"Ocupada\">Ocupada</option>\n");
      out.write("                                    <option value=\"Mantenimiento\">Mantenimiento</option>\n");
      out.write("                                </select>\n");
      out.write("                            </div>\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("                            <div class=\"input-group input-group-sm\" style=\"flex: 1 1 0;\">\n");
      out.write("                                <span class=\"input-group-text\"><i class=\"bi bi-building\"></i></span>\n");
      out.write("                                <input type=\"number\" class=\"form-control\" name=\"piso\" placeholder=\"Piso\" min=\"1\" step=\"1\" value=\"1\" required>\n");
      out.write("                            </div>\n");
      out.write("\n");
      out.write("\n");
      out.write("                            <!-- Espacio vacío -->\n");
      out.write("                            <div style=\"flex: 1;\"></div>\n");
      out.write("                            <div style=\"flex: 1;\"></div>\n");
      out.write("                            <div style=\"flex: 1;\"></div>\n");
      out.write("                        </div>\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("                        <!-- Fila de botones y búsqueda/filtros -->\n");
      out.write("                        <div class=\"d-flex gap-2 mt-2 justify-content-between align-items-center\">\n");
      out.write("                            <!-- Botones principales -->\n");
      out.write("                            <div class=\"d-flex gap-2\">\n");
      out.write("\n");
      out.write("                            </div>\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("                            <div class=\"d-flex flex-column align-items-end\">\n");
      out.write("                                <!-- Botones -->\n");
      out.write("                                <div class=\"d-flex gap-2 align-items-center mb-2\">\n");
      out.write("                                    <button type=\"submit\" class=\"btn btn-success btn-sm d-flex align-items-center\">\n");
      out.write("                                        <i class=\"bi bi-plus-circle me-1 text-white\"></i> Registrar\n");
      out.write("                                    </button>\n");
      out.write("                                    <button type=\"reset\" class=\"btn btn-secondary btn-sm d-flex align-items-center\">\n");
      out.write("                                        <i class=\"bi bi-x-circle me-1 text-white\"></i> Limpiar\n");
      out.write("                                    </button>\n");
      out.write("                                </div>\n");
      out.write("\n");
      out.write("                                <!-- Input de búsqueda debajo de los botones -->\n");
      out.write("                                <div class=\"d-flex gap-2 align-items-center\">\n");
      out.write("                                    <input id=\"customSearchHabitacion\" type=\"text\" class=\"form-control form-control-sm\" placeholder=\"Buscar...\" style=\"width: 180px;\">\n");
      out.write("                                </div>\n");
      out.write("                            </div>\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("                        </div>\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("                        ");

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
                        
      out.write("\n");
      out.write("                        <div id=\"totalColumnas\" style=\"background-color: #d6acc9; color: white; padding: 10px 16px; border-radius: 8px; display: inline-block; font-weight: 600; margin-top: 10px;\">\n");
      out.write("                            Total de columnas: ");
      out.print( totalColumnas);
      out.write("\n");
      out.write("                        </div>\n");
      out.write("                        ");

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
                        
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("                        ");

                            HabitacionImpl daos = new HabitacionImpl();
                            ArrayList<Habitacion> listas = (ArrayList<Habitacion>) daos.listarTodos();

                            // Usar un Set para contar los tipos únicos
                            Set<String> tiposUnicos = new HashSet<>();
                            for (Habitacion h : listas) {
                                tiposUnicos.add(h.getTipo());
                            }
                        
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("                        ");

                            HabitacionImpl daoss = new HabitacionImpl();
                            List<Habitacion> listaHabitaciones = daoss.listarTodos();

                            // Crear un mapa de piso -> cantidad
                            Map<Integer, Integer> pisos = new HashMap<>();
                            for (Habitacion h : listaHabitaciones) {
                                int piso = h.getPiso();
                                pisos.put(piso, pisos.getOrDefault(piso, 0) + 1);
                            }
                        
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("                        <div id=\"totalTipos\" style=\"background-color: #acd6b9; color: white; padding: 10px 16px; border-radius: 8px; display: inline-block; font-weight: 600; margin-top: 10px;\">\n");
      out.write("                            Total tipos de habitacion : ");
      out.print( tiposUnicos.size());
      out.write("\n");
      out.write("                        </div>\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("                        ");

                            HabitacionImpl impl = new HabitacionImpl();
                            List<HabitacionImpl.PisoInfo> listaPisos = impl.obtenerHabitacionesPorPiso();
                        
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("                        ");
 if (listaPisos.isEmpty()) { 
      out.write("\n");
      out.write("                        <div class=\"alert alert-warning text-center mt-3\">No hay habitaciones registradas.</div>\n");
      out.write("                        ");
 } else {
                            for (HabitacionImpl.PisoInfo piso : listaPisos) {
      out.write("\n");
      out.write("                        <div style=\"background-color: #6c757d; color: white; padding: 10px 16px; border-radius: 8px; display: inline-block; font-weight: 600; margin-top: 10px;\">\n");
      out.write("                            Piso ");
      out.print( piso.getPiso());
      out.write(':');
      out.write(' ');
      out.print( piso.getTotalHabitaciones());
      out.write(" habitaciones\n");
      out.write("                        </div>\n");
      out.write("                        ");
  }
                            }
                        
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("                        \n");
      out.write("\n");
      out.write("\n");
      out.write("                        ");

                            HabitacionImpl dao1 = new HabitacionImpl();

                            int totalDisponible = dao1.contarPorEstado("Disponible");
                            int totalOcupada = dao1.contarPorEstado("Ocupada");
                            int totalMantenimiento = dao1.contarPorEstado("Mantenimiento");
                        
      out.write("\n");
      out.write("\n");
      out.write("                        <div class=\"d-flex gap-2 mt-3\">\n");
      out.write("                            <!-- Disponible -->\n");
      out.write("                            <div style=\"background-color: #b0e4ff; color: #333; padding: 10px 16px; border-radius: 8px; font-weight: 600;\" class=\"text-white\">\n");
      out.write("                                Disponible: ");
      out.print( totalDisponible);
      out.write("\n");
      out.write("                            </div>\n");
      out.write("\n");
      out.write("                            <!-- Ocupada -->\n");
      out.write("                            <div style=\"background-color: #ffd6a5; color: #333; padding: 10px 16px; border-radius: 8px; font-weight: 600;\" class=\"text-white\">\n");
      out.write("                                Ocupada: ");
      out.print( totalOcupada);
      out.write("\n");
      out.write("                            </div>\n");
      out.write("\n");
      out.write("                            <!-- Mantenimiento -->\n");
      out.write("                            <div style=\"background-color: #b0bdff; color: #333; padding: 10px 16px; border-radius: 8px; font-weight: 600;\" class=\"text-white\">\n");
      out.write("                                Mantenimiento: ");
      out.print( totalMantenimiento);
      out.write("\n");
      out.write("                            </div>\n");
      out.write("                        </div>\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("                        <script>\n");
      out.write("                            // Obtener tabla y contar columnas\n");
      out.write("                            const tabla = document.getElementById('tablaHabitaciones');\n");
      out.write("                            const totalCols = tabla.tHead.rows[0].cells.length; // cuentas los <th> del primer <tr>\n");
      out.write("\n");
      out.write("                            // Mostrar el número en el div\n");
      out.write("                            document.getElementById('totalColumnas').textContent = 'Total de columnas: ' + totalCols;\n");
      out.write("                        </script>\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("                    </form>\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("                    <div class=\"table-responsive\">\n");
      out.write("                        <table id=\"tablaHabitaciones\" class=\"table table-bordered table-hover table-striped bg-white table-sm\" style=\"width:100%;\">\n");
      out.write("                            <thead class=\"table-white text-start\">\n");
      out.write("                                <tr>\n");
      out.write("                                    <th>ID Habitación</th>\n");
      out.write("                                    <th>Piso</th>\n");
      out.write("                                    <th>Número</th>\n");
      out.write("                                    <th>Tipo</th>\n");
      out.write("                                    <th>Precio</th>\n");
      out.write("                                    <th>Estado</th>\n");
      out.write("                                    <th>Descripción</th>\n");
      out.write("                                    <th>Acciones</th>\n");
      out.write("                                </tr>\n");
      out.write("                            </thead>\n");
      out.write("                            <tbody>\n");
      out.write("                                ");

                                    HabitacionImpl dao = new HabitacionImpl();
                                    ArrayList<Habitacion> lista = (ArrayList<Habitacion>) dao.listarTodos();
                                    if (lista != null && !lista.isEmpty()) {
                                        for (Habitacion h : lista) {
                                
      out.write("\n");
      out.write("                                <tr>\n");
      out.write("                                    <td class=\"text-start\">");
      out.print( h.getIdHabitacion());
      out.write("</td>\n");
      out.write("                                    <td class=\"text-start\">");
      out.print( h.getPiso());
      out.write("</td>\n");
      out.write("                                    <td class=\"text-start\">");
      out.print( h.getNumero());
      out.write("</td>\n");
      out.write("                                    <td class=\"text-start\">");
      out.print( h.getTipo());
      out.write("</td>\n");
      out.write("                                    <td class=\"text-start\">");
      out.print( h.getPrecio());
      out.write("</td>\n");
      out.write("                                    <td class=\"text-start\">");
      out.print( h.getEstado());
      out.write("</td>\n");
      out.write("                                    <td class=\"text-start\">");
      out.print( h.getDescripcion());
      out.write("</td>\n");
      out.write("                                    <td class=\"text-start\">\n");
      out.write("                                        <button class=\"btn btn-warning btn-sm text-white\">\n");
      out.write("                                            <i class=\"bi bi-pencil\"></i>\n");
      out.write("                                        </button>\n");
      out.write("\n");
      out.write("                                        <form class=\"deleteForm\" action=\"");
      out.print( request.getContextPath());
      out.write("/ServletHabitacion?action=delete\" method=\"post\" style=\"display:inline;\">\n");
      out.write("                                            <input type=\"hidden\" name=\"id_habitacion\" value=\"");
      out.print( h.getIdHabitacion());
      out.write("\">\n");
      out.write("                                            <button type=\"button\" class=\"btn btn-danger btn-sm text-white deleteBtn\">\n");
      out.write("                                                <i class=\"bi bi-trash\"></i>\n");
      out.write("                                            </button>\n");
      out.write("                                        </form>\n");
      out.write("                                    </td>\n");
      out.write("                                </tr>\n");
      out.write("                                ");

                                    }
                                } else {
                                
      out.write("\n");
      out.write("                                <tr>\n");
      out.write("                                    <td colspan=\"8\" class=\"text-start\">No hay habitaciones registradas</td>\n");
      out.write("                                </tr>\n");
      out.write("                                ");
 }
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("                            </tbody>\n");
      out.write("                        </table>\n");
      out.write("                    </div>\n");
      out.write("\n");
      out.write("\n");
      out.write("                    <!-- Inicializar DataTables con paginación -->\n");
      out.write("                    <script>\n");
      out.write("                        $(document).ready(function () {\n");
      out.write("                            var table = $('#tablaHabitaciones').DataTable({\n");
      out.write("                                \"pageLength\": 12,\n");
      out.write("                                \"lengthChange\": false,\n");
      out.write("                                \"scrollY\": \"400px\",\n");
      out.write("                                \"scrollCollapse\": true,\n");
      out.write("                                \"paging\": true,\n");
      out.write("                                \"ordering\": true,\n");
      out.write("                                \"language\": {\n");
      out.write("                                    \"search\": \"Buscar:\",\n");
      out.write("                                    \"info\": \"Mostrando _START_ a _END_ de _TOTAL_ registros\",\n");
      out.write("                                    \"paginate\": {\n");
      out.write("                                        \"first\": \"Primero\",\n");
      out.write("                                        \"last\": \"Último\",\n");
      out.write("                                        \"next\": \"Siguiente\",\n");
      out.write("                                        \"previous\": \"Anterior\"\n");
      out.write("                                    },\n");
      out.write("                                    \"emptyTable\": \"No hay datos disponibles\"\n");
      out.write("                                },\n");
      out.write("                                \"dom\": 'rt<\"bottom\"ip><\"clear\">', // oculta el input default de búsqueda\n");
      out.write("                            });\n");
      out.write("\n");
      out.write("                            // Conectar tu input personalizado\n");
      out.write("                            $('#customSearch').on('keyup', function () {\n");
      out.write("                                table.search(this.value).draw();\n");
      out.write("                            });\n");
      out.write("                        });\n");
      out.write("\n");
      out.write("                    </script>\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("                </div>\n");
      out.write("            </div>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("\n");
      out.write("        <script src=\"../scriptMenu.js\" type=\"text/javascript\"></script>\n");
      out.write("        <script src=\"https://cdn.jsdelivr.net/npm/sweetalert2@11\"></script>\n");
      out.write("\n");
      out.write("        <script>\n");
      out.write("                        function confirmLogout() {\n");
      out.write("                            Swal.fire({\n");
      out.write("                                title: '¿Cerrar sesión?',\n");
      out.write("                                text: \"¿Estás seguro de que deseas salir del sistema?\",\n");
      out.write("                                icon: 'warning',\n");
      out.write("                                showCancelButton: true,\n");
      out.write("                                confirmButtonColor: '#d33', // rojo profesional\n");
      out.write("                                cancelButtonColor: '#3085d6', // azul suave\n");
      out.write("                                confirmButtonText: 'Sí, salir',\n");
      out.write("                                cancelButtonText: 'Cancelar',\n");
      out.write("                                reverseButtons: true\n");
      out.write("                            }).then((result) => {\n");
      out.write("                                if (result.isConfirmed) {\n");
      out.write("                                    // Redirige al servlet para cerrar sesión\n");
      out.write("                                    window.location.href = '");
      out.print( request.getContextPath());
      out.write("/ServletSignOut';\n");
      out.write("                                }\n");
      out.write("                            })\n");
      out.write("                        }\n");
      out.write("        </script>\n");
      out.write("        <script>\n");
      out.write("            document.addEventListener(\"DOMContentLoaded\", function () {\n");
      out.write("                const deleteButtons = document.querySelectorAll(\".deleteBtn\");\n");
      out.write("\n");
      out.write("                deleteButtons.forEach(btn => {\n");
      out.write("                    btn.addEventListener(\"click\", function () {\n");
      out.write("                        const form = this.closest(\"form\"); // Obtener el formulario correspondiente\n");
      out.write("                        Swal.fire({\n");
      out.write("                            title: '¿Estás seguro?',\n");
      out.write("                            text: \"¡No podrás revertir esto!\",\n");
      out.write("                            icon: 'warning',\n");
      out.write("                            showCancelButton: true,\n");
      out.write("                            confirmButtonColor: '#d33',\n");
      out.write("                            cancelButtonColor: '#3085d6',\n");
      out.write("                            confirmButtonText: 'Sí, eliminar',\n");
      out.write("                            cancelButtonText: 'Cancelar'\n");
      out.write("                        }).then((result) => {\n");
      out.write("                            if (result.isConfirmed) {\n");
      out.write("                                form.submit(); // Envía el formulario si confirma\n");
      out.write("                            }\n");
      out.write("                        })\n");
      out.write("                    });\n");
      out.write("                });\n");
      out.write("            });\n");
      out.write("        </script>\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("    </body>\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("</html>\n");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
