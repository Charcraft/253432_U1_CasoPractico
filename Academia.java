// Guarda los proyectos de la Academia en un arreglo de objetos.
// Al año se registran aproximadamente 10 proyectos, por eso la capacidad fija es 10.
public class Academia {

    public static final int CAPACIDAD_MAXIMA = 10;

    private Proyecto[] proyectos;
    private int total;

    public Academia() {
        proyectos = new Proyecto[CAPACIDAD_MAXIMA];
        total = 0;
    }

    // Agrega un proyecto al arreglo de objetos validando cupo, campos, fechas y folio único.
    public boolean agregar(Proyecto nuevo) {
        if (nuevo == null || total >= proyectos.length) {
            return false;
        }
        if (nuevo.getFolio().isEmpty() || nuevo.getTitulo().isEmpty()) {
            return false;
        }
        if (!Proyecto.esFechaValida(nuevo.getFechaInicio())
                || !Proyecto.esFechaValida(nuevo.getFechaFin())) {
            return false;
        }
        if (nuevo.getFechaFin().compareTo(nuevo.getFechaInicio()) < 0) {
            return false;
        }
        if (!Proyecto.esEstadoValido(nuevo.getEstado())) {
            return false;
        }
        if (buscar(nuevo.getFolio()) != null) {
            return false;
        }
        proyectos[total] = nuevo;
        total++;
        return true;
    }

    // Busca un proyecto por su folio (sin distinguir mayúsculas/minúsculas). Regresa null si no existe.
    public Proyecto buscar(String folio) {
        if (folio == null || folio.trim().isEmpty()) {
            return null;
        }
        String buscado = folio.trim();
        for (int i = 0; i < total; i++) {
            if (proyectos[i].getFolio().equalsIgnoreCase(buscado)) {
                return proyectos[i];
            }
        }
        return null;
    }

    // Regresa todos los proyectos registrados en un arreglo exacto.
    public Proyecto[] listarTodos() {
        Proyecto[] resultado = new Proyecto[total];
        for (int i = 0; i < total; i++) {
            resultado[i] = proyectos[i];
        }
        return resultado;
    }

    // Regresa únicamente los proyectos que siguen activos en un arreglo de objetos.
    public Proyecto[] listarActivos() {
        Proyecto[] activos = new Proyecto[total];
        int n = 0;
        for (int i = 0; i < total; i++) {
            if (proyectos[i].estaActivo()) {
                activos[n] = proyectos[i];
                n++;
            }
        }
        Proyecto[] resultado = new Proyecto[n];
        for (int i = 0; i < n; i++) {
            resultado[i] = activos[i];
        }
        return resultado;
    }

    // Cambia el estado de un proyecto existente validando que el nuevo estado sea válido.
    public boolean cambiarEstado(String folio, String nuevoEstado) {
        if (!Proyecto.esEstadoValido(nuevoEstado)) {
            return false;
        }
        Proyecto p = buscar(folio);
        if (p == null) {
            return false;
        }
        p.setEstado(nuevoEstado);
        return true;
    }

    // Marca como terminados los proyectos activos cuya fecha estimada de término ya pasó.
    // Regresa -1 si la fecha ingresada no es válida; si es válida, regresa cuántos proyectos cambiaron.
    public int actualizarTerminados(String fechaHoy) {
        if (!Proyecto.esFechaValida(fechaHoy)) {
            return -1;
        }
        String hoy = fechaHoy.trim();
        int cambiados = 0;
        for (int i = 0; i < total; i++) {
            if (proyectos[i].estaActivo()
                    && proyectos[i].getFechaFin().compareTo(hoy) < 0) {
                proyectos[i].setEstado("terminado");
                cambiados++;
            }
        }
        return cambiados;
    }

    // Genera un reporte consolidado de proyectos activos para la Dirección de Carrera.
    public String generarReporteActivos() {
        Proyecto[] activos = listarActivos();
        int terminados = total - activos.length;
        StringBuilder sb = new StringBuilder();
        sb.append("=== REPORTE DE PROYECTOS ACTIVOS ===\n");
        sb.append("Registrados: ").append(total).append(" / ").append(proyectos.length)
          .append(" | Activos: ").append(activos.length)
          .append(" | Terminados: ").append(terminados).append("\n");
        if (activos.length == 0) {
            sb.append("No hay proyectos activos registrados actualmente.");
        } else {
            sb.append("Listado de proyectos activos:\n");
            for (int i = 0; i < activos.length; i++) {
                sb.append("  ").append(i + 1).append(". ").append(activos[i]).append("\n");
            }
        }
        return sb.toString().trim();
    }

    public int getTotal() {
        return total;
    }

    public int getCapacidad() {
        return proyectos.length;
    }
}
