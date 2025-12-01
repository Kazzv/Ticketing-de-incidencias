import java.util.ArrayList;
import java.util.List;

public class GestorIncidencias {

    private List<Incidencia> incidencias;
    private List<Equipo> equipos;
    private List<Tecnico> tecnicos;
    private List<Usuario> usuarios;
    private int siguienteIdIncidencia;
    private int siguienteIdEquipo;
    private int siguienteIdUsuario;

    public GestorIncidencias() {
        this.incidencias = new ArrayList<>();
        this.equipos = new ArrayList<>();
        this.tecnicos = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.siguienteIdIncidencia = 1;
        this.siguienteIdEquipo = 1;
        this.siguienteIdUsuario = 1;

        cargarDatosIniciales();
    }

    private void cargarDatosIniciales() {
        Usuario u1 = registrarUsuario("Alumno 1", "alumno1@uv.mx");
        Usuario u2 = registrarUsuario("Docente 1", "docente1@uv.mx");

        Tecnico t1 = registrarTecnico("Tecnico Irwing", "ibaniez@uv.mx", "Hardware");
        Tecnico t2 = registrarTecnico("Tecnico de la cueva", "cueva@uv.mx", "Red");

        Equipo e1 = registrarEquipo("PC-01", "LAB-LIS A1", "Equipo de laboratorio");
        Equipo e2 = registrarEquipo("PC-02", "LAB-LIS A2", "Equipo de laboratorio");

        registrarIncidencia("Pantalla azul",
                "Al iniciar Windows aparece pantalla azul.",
                TipoIncidencia.SOFTWARE, Prioridad.ALTA,
                e1.getId(), u1.getId());

        registrarIncidencia("Sin conexión a red",
                "El equipo no obtiene dirección IP.",
                TipoIncidencia.RED, Prioridad.MEDIA,
                e2.getId(), u2.getId());
    }


    public Usuario registrarUsuario(String nombre, String correo) {
        Usuario u = new Usuario(siguienteIdUsuario++, nombre, correo);
        usuarios.add(u);
        return u;
    }

    public Tecnico registrarTecnico(String nombre, String correo, String especialidad) {
        Tecnico t = new Tecnico(siguienteIdUsuario++, nombre, correo, especialidad);
        tecnicos.add(t);
        usuarios.add(t); 
        return t;
    }

    public Equipo registrarEquipo(String nombre, String ubicacion, String descripcion) {
        Equipo e = new Equipo(siguienteIdEquipo++, nombre, ubicacion, descripcion);
        equipos.add(e);
        return e;
    }


    public Incidencia registrarIncidencia(String titulo, String descripcion,
                                          TipoIncidencia tipo, Prioridad prioridad,
                                          int idEquipo, int idUsuarioReportante) {

        Equipo eq = buscarEquipoPorId(idEquipo);
        Usuario u = buscarUsuarioPorId(idUsuarioReportante);

        if (eq == null || u == null) {
            return null;
        }

        Incidencia inc = new Incidencia(siguienteIdIncidencia++, titulo, descripcion,
                tipo, prioridad, eq, u);

        incidencias.add(inc);
        return inc;
    }

    public Incidencia buscarIncidenciaPorId(int id) {
        for (Incidencia i : incidencias) {
            if (i.getId() == id) {
                return i;
            }
        }
        return null;
    }

    public Equipo buscarEquipoPorId(int id) {
        for (Equipo e : equipos) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    public Usuario buscarUsuarioPorId(int id) {
        for (Usuario u : usuarios) {
            if (u.getId() == id) {
                return u;
            }
        }
        return null;
    }

    public Tecnico buscarTecnicoPorId(int id) {
        for (Tecnico t : tecnicos) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }

    public boolean asignarTecnicoAIncidencia(int idIncidencia, int idTecnico) {
        Incidencia inc = buscarIncidenciaPorId(idIncidencia);
        Tecnico tec = buscarTecnicoPorId(idTecnico);

        if (inc == null || tec == null) {
            return false;
        }

        inc.asignarTecnico(tec);
        return true;
    }

    public boolean cambiarEstadoIncidencia(int idIncidencia, EstadoIncidencia nuevoEstado) {
        Incidencia inc = buscarIncidenciaPorId(idIncidencia);
        if (inc == null) {
            return false;
        }
        inc.actualizarEstado(nuevoEstado);
        return true;
    }


    public List<Incidencia> listarIncidencias() {
        return new ArrayList<>(incidencias);
    }

    public List<Incidencia> filtrarPorEstado(EstadoIncidencia estado) {
        List<Incidencia> resultado = new ArrayList<>();
        for (Incidencia i : incidencias) {
            if (i.getEstado() == estado) {
                resultado.add(i);
            }
        }
        return resultado;
    }

    public List<Incidencia> filtrarPorTipo(TipoIncidencia tipo) {
        List<Incidencia> resultado = new ArrayList<>();
        for (Incidencia i : incidencias) {
            if (i.getTipo() == tipo) {
                resultado.add(i);
            }
        }
        return resultado;
    }

    public List<Incidencia> filtrarPorEquipo(int idEquipo) {
        List<Incidencia> resultado = new ArrayList<>();
        for (Incidencia i : incidencias) {
            if (i.getEquipo().getId() == idEquipo) {
                resultado.add(i);
            }
        }
        return resultado;
    }

    public List<Incidencia> filtrarPorTecnico(int idTecnico) {
        List<Incidencia> resultado = new ArrayList<>();
        for (Incidencia i : incidencias) {
            if (i.getTecnicoAsignado() != null &&
                    i.getTecnicoAsignado().getId() == idTecnico) {
                resultado.add(i);
            }
        }
        return resultado;
    }


    public void generarReporteBasico() {
        int abiertas = 0, enProceso = 0, resueltas = 0, cerradas = 0;
        int hardware = 0, software = 0, red = 0;
        int baja = 0, media = 0, alta = 0, critica = 0;

        for (Incidencia i : incidencias) {
            switch (i.getEstado()) {
                case ABIERTA -> abiertas++;
                case EN_PROCESO -> enProceso++;
                case RESUELTA -> resueltas++;
                case CERRADA -> cerradas++;
            }

            switch (i.getTipo()) {
                case TipoIncidencia.HARDWARE -> hardware++;
                case TipoIncidencia.SOFTWARE -> software++;
                case TipoIncidencia.RED -> red++;
                default -> {}
            }

            switch (i.getPrioridad()) {
                case BAJA -> baja++;
                case MEDIA -> media++;
                case ALTA -> alta++;
                case CRITICA -> critica++;
            }
        }

        System.out.println("===== REPORTE BÁSICO DEL LABORATORIO =====");
        System.out.println("-- Incidencias por estado --");
        System.out.println("ABIERTAS: " + abiertas);
        System.out.println("EN_PROCESO: " + enProceso);
        System.out.println("RESUELTAS: " + resueltas);
        System.out.println("CERRADAS: " + cerradas);

        System.out.println("\n-- Incidencias por tipo --");
        System.out.println("HARDWARE: " + hardware);
        System.out.println("SOFTWARE: " + software);
        System.out.println("RED: " + red);

        System.out.println("\n-- Incidencias por prioridad --");
        System.out.println("BAJA: " + baja);
        System.out.println("MEDIA: " + media);
        System.out.println("ALTA: " + alta);
        System.out.println("CRITICA: " + critica);
        System.out.println("==========================================");
    }


    public List<Equipo> getEquipos() {
        return new ArrayList<>(equipos);
    }

    public List<Tecnico> getTecnicos() {
        return new ArrayList<>(tecnicos);
    }

    public List<Usuario> getUsuarios() {
        return new ArrayList<>(usuarios);
    }
}