package org.apache.jsp.vPago;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import model.Pago;
import impl.PagoImpl;
import model.Cliente;
import java.util.ArrayList;
import impl.ClienteImpl;

public final class vListPago_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("               <a class=\"nav-link\" href=\"");
      out.print( request.getContextPath());
      out.write("/vCliente/vListCliente.jsp\"><i class=\"bi bi-people-fill\"></i><span class=\"label\">Clientes</span></a>\n");
      out.write("                <a class=\"nav-link\" href=\"");
      out.print( request.getContextPath());
      out.write("/vReserva/vListReserva.jsp\"><i class=\"bi bi-calendar-check-fill\"></i><span class=\"label\">Reservas</span></a>\n");
      out.write("                <a class=\"nav-link\" href=\"");
      out.print( request.getContextPath());
      out.write("/vPago/vListPago.jsp\"><i class=\"bi bi-cash-stack\"></i><span class=\"label\">Pagos</span></a>\n");
      out.write("                <a class=\"nav-link\" href=\"#\"><i class=\"bi bi-gear-fill\"></i><span class=\"label\">Configuración</span></a>\n");
      out.write("                \n");
      out.write("                \n");
      out.write("                \n");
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
      out.write("                    <h4 class=\"mb-0\">Historial de pagos</h4>\n");
      out.write("                    <button class=\"btn btn-secondary\" data-bs-toggle=\"modal\" data-bs-target=\"#modalNuevoCliente\">\n");
      out.write("                        <i class=\"bi bi-person fs-4\"></i>\n");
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
      out.write("                    \n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("                    <div class=\"table-responsive\">\n");
      out.write("                        <table id=\"tablaPagos\" class=\"table table-bordered table-hover table-striped bg-white table-sm\" style=\"width:100%;\">\n");
      out.write("    <thead class=\"table-white text-start\">\n");
      out.write("        <tr>\n");
      out.write("            <th>ID Pago</th>\n");
      out.write("            <th>ID Reserva</th>\n");
      out.write("            <th>Método de Pago</th>\n");
      out.write("            <th>Monto</th>\n");
      out.write("            <th>Fecha de Pago</th>\n");
      out.write("            <th>Estado</th>\n");
      out.write("            <th>Acciones</th>\n");
      out.write("        </tr>\n");
      out.write("    </thead>\n");
      out.write("    <tbody>\n");
      out.write("        ");

            PagoImpl dao = new PagoImpl();
            ArrayList<Pago> lista = (ArrayList<Pago>) dao.listAll();
            if (lista != null && !lista.isEmpty()) {
                for (Pago p : lista) {
        
      out.write("\n");
      out.write("        <tr>\n");
      out.write("            <td class=\"text-start\">");
      out.print( p.getIdPago() );
      out.write("</td>\n");
      out.write("            <td class=\"text-start\">");
      out.print( p.getIdReserva() );
      out.write("</td>\n");
      out.write("            <td class=\"text-start\">");
      out.print( p.getMetodoPago() );
      out.write("</td>\n");
      out.write("            <td class=\"text-start\">$");
      out.print( String.format("%.2f", p.getMonto()) );
      out.write("</td>\n");
      out.write("            <td class=\"text-start\">");
      out.print( p.getFechaPago() );
      out.write("</td>\n");
      out.write("            <td class=\"text-start\">");
      out.print( p.getEstado() );
      out.write("</td>\n");
      out.write("            <td class=\"text-start\">\n");
      out.write("                <!-- Botón Editar -->\n");
      out.write("                <button class=\"btn btn-warning btn-sm text-white\"><i class=\"bi bi-pencil\"></i></button>\n");
      out.write("\n");
      out.write("                <!-- Formulario para eliminar -->\n");
      out.write("                <form class=\"deleteForm\" action=\"");
      out.print( request.getContextPath() );
      out.write("/ServletPago?action=delete\" method=\"post\" style=\"display:inline;\">\n");
      out.write("                    <input type=\"hidden\" name=\"id_pago\" value=\"");
      out.print( p.getIdPago() );
      out.write("\">\n");
      out.write("                    <button type=\"button\" class=\"btn btn-danger btn-sm text-white deleteBtn\">\n");
      out.write("                        <i class=\"bi bi-trash\"></i>\n");
      out.write("                    </button>\n");
      out.write("                </form>\n");
      out.write("            </td>\n");
      out.write("        </tr>\n");
      out.write("        ");
 
                } // fin del for
            } else { 
        
      out.write("\n");
      out.write("        <tr>\n");
      out.write("            <td colspan=\"7\" class=\"text-start text-center\">No hay pagos registrados</td>\n");
      out.write("        </tr>\n");
      out.write("        ");
 } 
      out.write("\n");
      out.write("    </tbody>\n");
      out.write("</table>\n");
      out.write("\n");
      out.write("                    </div>\n");
      out.write("\n");
      out.write("                    <!-- Inicializar DataTables con paginación -->\n");
      out.write("                    <script>\n");
      out.write("                        $(document).ready(function () {\n");
      out.write("                            var table = $('#tablaClientes').DataTable({\n");
      out.write("                                \"pageLength\": 12,\n");
      out.write("                                \"lengthChange\": false,\n");
      out.write("                                \"scrollY\": \"500px\",\n");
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
