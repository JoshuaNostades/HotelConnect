<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <title>Registro de Trabajador</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

        <style>
            body {
                background: #f5f7fa;
                font-family: 'Segoe UI', sans-serif;
                padding: 40px;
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
                min-height: 270px;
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
    <body>


        <!-- Botón que abre el modal -->
        <button type="button" class="btn btn-primary btn-sm" data-bs-toggle="modal" data-bs-target="#modalRegistro">
            <i class="bi bi-person-plus me-1"></i> Nuevo Trabajador
        </button>





        <!-- Modal Registro de Trabajador -->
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
                                        <button class="btn btn-warning btn-md text-secondary">
                                            <i class="bi bi-check-circle me-1"></i> Registrar
                                        </button>

                                    </div>
                                    
                                    
                                </div>
                                 
                                    

                            </div>
                        </form>
                    </div>

                </div>
            </div>
        </div>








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

            // Etapa 1 ? desbloquea Etapa 2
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

            // Etapa 2 ? desbloquea Etapa 3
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
