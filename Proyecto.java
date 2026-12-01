// Un proyecto de investigación de la Academia.
// Cada proyecto tiene un folio único, un título, fechas y su estado.
public class Proyecto {

    private String folio;
    private String titulo;
    private String fechaInicio;   // formato aaaa-mm-dd
    private String fechaFin;      // fecha estimada de término
    private String estado;        // "activo" o "terminado"

    public Proyecto(String folio, String titulo, String fechaInicio,
                    String fechaFin, String estado) {
        this.folio = folio;
        this.titulo = titulo;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
    }

    public String getFolio() {
        return folio;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public boolean estaActivo() {
        return estado.equals("activo");
    }

    // toString corto para imprimirlo en los listados
    public String toString() {
        return folio + " | " + titulo + " | " + fechaInicio
                + " -> " + fechaFin + " | " + estado;
    }
}
