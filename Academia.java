// Guarda los proyectos de la Academia en un arreglo de objetos.
// Al año se registran unos 10 proyectos, por eso el arreglo es de 10.
public class Academia {

    private Proyecto[] proyectos;
    private int total;

    public Academia() {
        proyectos = new Proyecto[10];
        total = 0;
    }

    // Agrega un proyecto. Regresa false si el folio ya existe
    // o si ya no cabe otro proyecto en el arreglo.
    public boolean agregar(Proyecto nuevo) {
        if (total >= proyectos.length) {
            return false;
        }
        if (buscar(nuevo.getFolio()) != null) {
            return false;
        }
        proyectos[total] = nuevo;
        total++;
        return true;
    }

    // Busca un proyecto por su folio. Regresa null si no existe.
    public Proyecto buscar(String folio) {
        for (int i = 0; i < total; i++) {
            if (proyectos[i].getFolio().equals(folio)) {
                return proyectos[i];
            }
        }
        return null;
    }

    // Regresa los proyectos que siguen activos.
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

    // Cambia el estado de un proyecto. Regresa false si no existe.
    public boolean cambiarEstado(String folio, String nuevoEstado) {
        Proyecto p = buscar(folio);
        if (p == null) {
            return false;
        }
        p.setEstado(nuevoEstado);
        return true;
    }

    // Marca como terminados los proyectos cuya fecha de término
    // ya pasó. Las fechas están en formato aaaa-mm-dd, así que
    // se pueden comparar como texto. Regresa cuántos cambió.
    public int actualizarTerminados(String fechaHoy) {
        int cambiados = 0;
        for (int i = 0; i < total; i++) {
            if (proyectos[i].estaActivo()
                    && proyectos[i].getFechaFin().compareTo(fechaHoy) < 0) {
                proyectos[i].setEstado("terminado");
                cambiados++;
            }
        }
        return cambiados;
    }

    public int getTotal() {
        return total;
    }
}
