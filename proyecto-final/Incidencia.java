import java.time.LocalDateTime;

public class Incidencia {

    private int id;
    private String titulo;
    private String descripcion;
    private TipoIncidencia tipo;
    private Prioridad prioridad;
    private EstadoIncidencia estado;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaCierre;
    private Equipo equipo;
    private Usuario reportante;
    private Tecnico tecnicoAsignado;

    public Incidencia(int id, String titulo, String descripcion,
                      TipoIncidencia tipo, Prioridad prioridad,
                      Equipo equipo, Usuario reportante) {

        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.prioridad = prioridad;
        this.estado = EstadoIncidencia.ABIERTA;
        this.fechaCreacion = LocalDateTime.now();
        this.equipo = equipo;
        this.reportante = reportante;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public TipoIncidencia getTipo() {
        return tipo;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    public EstadoIncidencia getEstado() {
        return estado;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public LocalDateTime getFechaCierre() {
        return fechaCierre;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public Usuario getReportante() {
        return reportante;
    }

    public Tecnico getTecnicoAsignado() {
        return tecnicoAsignado;
    }

    public void asignarTecnico(Tecnico tecnico) {
        this.tecnicoAsignado = tecnico;
    }

    public void actualizarEstado(EstadoIncidencia nuevoEstado) {
        this.estado = nuevoEstado;
        if (nuevoEstado == EstadoIncidencia.RESUELTA
                || nuevoEstado == EstadoIncidencia.CERRADA) {
            this.fechaCierre = LocalDateTime.now();
        }
    }

    @Override
    public String toString() {
        String tecnicoStr = (tecnicoAsignado != null) ?
                tecnicoAsignado.getNombre() : "SIN ASIGNAR";

        return "Incidencia{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", tipo=" + tipo +
                ", prioridad=" + prioridad +
                ", estado=" + estado +
                ", equipo=" + equipo.getNombre() +
                ", tecnicoAsignado=" + tecnicoStr +
                '}';
    }
}