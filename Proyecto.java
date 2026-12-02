import java.time.LocalDate;
import java.time.format.DateTimeParseException;

// Un proyecto de investigación o desarrollo tecnológico de la Academia.
// Cada proyecto tiene un folio único, un título, fechas y su estado.
public class Proyecto {

    private String folio;
    private String titulo;
    private String fechaInicio;   // formato aaaa-mm-dd
    private String fechaFin;      // fecha estimada de término (aaaa-mm-dd)
    private String estado;        // "activo" o "terminado"

    public Proyecto(String folio, String titulo, String fechaInicio,
                    String fechaFin, String estado) {
        this.folio = folio != null ? folio.trim() : "";
        this.titulo = titulo != null ? titulo.trim() : "";
        this.fechaInicio = fechaInicio != null ? fechaInicio.trim() : "";
        this.fechaFin = fechaFin != null ? fechaFin.trim() : "";
        this.estado = estado != null ? estado.trim().toLowerCase() : "";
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
        if (esEstadoValido(estado)) {
            this.estado = estado.trim().toLowerCase();
        }
    }

    public boolean estaActivo() {
        return "activo".equals(estado);
    }

    public static boolean esEstadoValido(String estado) {
        if (estado == null) {
            return false;
        }
        String normalizado = estado.trim().toLowerCase();
        return "activo".equals(normalizado) || "terminado".equals(normalizado);
    }

    public static boolean esFechaValida(String fecha) {
        if (fecha == null || !fecha.trim().matches("\\d{4}-\\d{2}-\\d{2}")) {
            return false;
        }
        try {
            LocalDate.parse(fecha.trim());
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    // Representación compacta para listados y reportes en consola
    @Override
    public String toString() {
        return folio + " | " + titulo + " | " + fechaInicio
                + " -> " + fechaFin + " | " + estado;
    }
}
