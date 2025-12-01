import java.util.List;
import java.util.Scanner;

public class ConsolaTicketing {

    public static void main(String[] args) {
        GestorIncidencias gestor = new GestorIncidencias();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero(scanner, "Elige una opción: ");

            switch (opcion) {
                case 1 -> registrarIncidenciaPorConsola(gestor, scanner);    
                case 2 -> asignarTecnicoPorConsola(gestor, scanner);         
                case 3 -> cambiarEstadoPorConsola(gestor, scanner);          
                case 4 -> listarIncidencias(gestor);                         
                case 5 -> filtrarPorEstadoPorConsola(gestor, scanner);       
                case 6 -> filtrarPorEquipoPorConsola(gestor, scanner);       
                case 7 -> generarReporte(gestor);                            
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción no válida.");
            }

            System.out.println();
        } while (opcion != 0);

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("===== SISTEMA DE TICKETING LAB-LIS =====");
        System.out.println("1. Registrar nueva incidencia");
        System.out.println("2. Asignar técnico a incidencia");
        System.out.println("3. Cambiar estado de incidencia");
        System.out.println("4. Listar todas las incidencias");
        System.out.println("5. Filtrar incidencias por estado");
        System.out.println("6. Consultar incidencias por equipo");
        System.out.println("7. Generar reporte básico");
        System.out.println("0. Salir");
    }

    private static int leerEntero(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        while (!scanner.hasNextInt()) {
            System.out.print("Valor inválido. Intenta de nuevo: ");
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine(); 
        return valor;
    }

    private static void registrarIncidenciaPorConsola(GestorIncidencias gestor, Scanner scanner) {
        System.out.println("=== Registrar nueva incidencia ===");

        System.out.print("Título: ");
        String titulo = scanner.nextLine();

        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine();

        System.out.println("Tipo de incidencia (1-HARDWARE, 2-SOFTWARE, 3-RED): ");
        int opcTipo = leerEntero(scanner, "> ");
        TipoIncidencia tipo = switch (opcTipo) {
            case 1 -> TipoIncidencia.HARDWARE;
            case 2 -> TipoIncidencia.SOFTWARE;
            case 3 -> TipoIncidencia.RED;
            default -> TipoIncidencia.SOFTWARE;
        };

        System.out.println("Prioridad (1-BAJA, 2-MEDIA, 3-ALTA, 4-CRITICA): ");
        int opcPrio = leerEntero(scanner, "> ");
        Prioridad prioridad = switch (opcPrio) {
            case 1 -> Prioridad.BAJA;
            case 2 -> Prioridad.MEDIA;
            case 3 -> Prioridad.ALTA;
            case 4 -> Prioridad.CRITICA;
            default -> Prioridad.MEDIA;
        };

        List<Equipo> equipos = gestor.getEquipos();
        if (equipos.isEmpty()) {
            System.out.println("No hay equipos registrados. Registra primero un equipo en el código.");
            return;
        }

        System.out.println("Equipos disponibles:");
        for (Equipo e : equipos) {
            System.out.println(e.getId() + " - " + e.getNombre() + " (" + e.getUbicacion() + ")");
        }
        int idEquipo = leerEntero(scanner, "Id del equipo: ");

        List<Usuario> usuarios = gestor.getUsuarios();
        System.out.println("Usuarios disponibles (reportantes):");
        for (Usuario u : usuarios) {
            System.out.println(u.getId() + " - " + u.getNombre());
        }
        int idUsuario = leerEntero(scanner, "Id del usuario que reporta: ");

        Incidencia inc = gestor.registrarIncidencia(titulo, descripcion, tipo, prioridad, idEquipo, idUsuario);

        if (inc != null) {
            System.out.println("Incidencia registrada con éxito: " + inc);
        } else {
            System.out.println("No se pudo registrar la incidencia (revisa IDs de equipo/usuario).");
        }
    }

    private static void asignarTecnicoPorConsola(GestorIncidencias gestor, Scanner scanner) {
        System.out.println("=== Asignar técnico a incidencia ===");
        int idIncidencia = leerEntero(scanner, "Id de la incidencia: ");

        List<Tecnico> tecnicos = gestor.getTecnicos();
        if (tecnicos.isEmpty()) {
            System.out.println("No hay técnicos registrados.");
            return;
        }

        System.out.println("Técnicos disponibles:");
        for (Tecnico t : tecnicos) {
            System.out.println(t.getId() + " - " + t.getNombre() +
                    " (" + t.getEspecialidad() + ")");
        }

        int idTecnico = leerEntero(scanner, "Id del técnico: ");

        boolean ok = gestor.asignarTecnicoAIncidencia(idIncidencia, idTecnico);
        if (ok) {
            System.out.println("Técnico asignado correctamente.");
        } else {
            System.out.println("Error al asignar técnico. Verifica los IDs.");
        }
    }

    private static void cambiarEstadoPorConsola(GestorIncidencias gestor, Scanner scanner) {
        System.out.println("=== Cambiar estado de incidencia ===");
        int idIncidencia = leerEntero(scanner, "Id de la incidencia: ");

        System.out.println("Nuevo estado (1-ABIERTA, 2-EN_PROCESO, 3-RESUELTA, 4-CERRADA): ");
        int opcEstado = leerEntero(scanner, "> ");

        EstadoIncidencia estado = switch (opcEstado) {
            case 1 -> EstadoIncidencia.ABIERTA;
            case 2 -> EstadoIncidencia.EN_PROCESO;
            case 3 -> EstadoIncidencia.RESUELTA;
            case 4 -> EstadoIncidencia.CERRADA;
            default -> EstadoIncidencia.ABIERTA;
        };

        boolean ok = gestor.cambiarEstadoIncidencia(idIncidencia, estado);
        if (ok) {
            System.out.println("Estado actualizado correctamente.");
        } else {
            System.out.println("No se encontró la incidencia.");
        }
    }

    private static void listarIncidencias(GestorIncidencias gestor) {
        System.out.println("=== Listado de incidencias ===");
        List<Incidencia> lista = gestor.listarIncidencias();
        if (lista.isEmpty()) {
            System.out.println("No hay incidencias registradas.");
        } else {
            for (Incidencia i : lista) {
                System.out.println(i);
            }
        }
    }

    private static void filtrarPorEstadoPorConsola(GestorIncidencias gestor, Scanner scanner) {
        System.out.println("=== Filtrar por estado ===");
        System.out.println("Estado (1-ABIERTA, 2-EN_PROCESO, 3-RESUELTA, 4-CERRADA): ");
        int opcEstado = leerEntero(scanner, "> ");

        EstadoIncidencia estado = switch (opcEstado) {
            case 1 -> EstadoIncidencia.ABIERTA;
            case 2 -> EstadoIncidencia.EN_PROCESO;
            case 3 -> EstadoIncidencia.RESUELTA;
            case 4 -> EstadoIncidencia.CERRADA;
            default -> EstadoIncidencia.ABIERTA;
        };

        List<Incidencia> lista = gestor.filtrarPorEstado(estado);
        if (lista.isEmpty()) {
            System.out.println("No hay incidencias con estado " + estado);
        } else {
            for (Incidencia i : lista) {
                System.out.println(i);
            }
        }
    }

    private static void filtrarPorEquipoPorConsola(GestorIncidencias gestor, Scanner scanner) {
        System.out.println("=== Incidencias por equipo ===");
        List<Equipo> equipos = gestor.getEquipos();
        if (equipos.isEmpty()) {
            System.out.println("No hay equipos registrados.");
            return;
        }

        System.out.println("Equipos:");
        for (Equipo e : equipos) {
            System.out.println(e.getId() + " - " + e.getNombre() +
                    " (" + e.getUbicacion() + ")");
        }

        int idEquipo = leerEntero(scanner, "Id del equipo: ");
        List<Incidencia> lista = gestor.filtrarPorEquipo(idEquipo);

        if (lista.isEmpty()) {
            System.out.println("No hay incidencias para ese equipo.");
        } else {
            for (Incidencia i : lista) {
                System.out.println(i);
            }
        }
    }

    private static void generarReporte(GestorIncidencias gestor) {
        gestor.generarReporteBasico();
    }
}