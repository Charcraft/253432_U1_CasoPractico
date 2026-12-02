import java.util.Scanner;

// Menú en consola para la Academia de Ingeniería en TI e Innovación Digital.
// Permite registrar proyectos, consultar activos, buscar por folio, actualizar estados y generar reportes.
public class Principal {

    public static void main(String[] args) {
        Academia academia = new Academia();

        // Tres proyectos de ejemplo precargados en el arreglo de objetos
        academia.agregar(new Proyecto("PROY-001", "Sistema de control de asistencia",
                "2026-01-15", "2026-06-30", "terminado"));
        academia.agregar(new Proyecto("PROY-002", "Plataforma de tutorias en linea",
                "2026-02-01", "2027-02-28", "activo"));
        academia.agregar(new Proyecto("PROY-003", "App de seguimiento de egresados",
                "2026-03-10", "2027-05-15", "activo"));

        Scanner sc = new Scanner(System.in, "UTF-8");
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n--- ACADEMIA DE INGENIERIA EN TI ---");
            System.out.println("1. Registrar proyecto");
            System.out.println("2. Ver proyectos activos");
            System.out.println("3. Buscar proyecto por folio");
            System.out.println("4. Cambiar estado de un proyecto");
            System.out.println("5. Actualizar terminados por fecha");
            System.out.println("6. Generar reporte de proyectos activos");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");

            if (!sc.hasNextLine()) {
                break;
            }
            String entrada = sc.nextLine().trim();
            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Error: ingresa un numero valido entre 0 y 6.");
                opcion = -1;
                continue;
            }

            if (opcion == 1) {
                if (academia.getTotal() >= academia.getCapacidad()) {
                    System.out.println("Error: el arreglo esta lleno (maximo "
                            + academia.getCapacidad() + " proyectos por anio).");
                    continue;
                }
                System.out.print("Folio: ");
                String folio = sc.nextLine().trim();
                System.out.print("Titulo: ");
                String titulo = sc.nextLine().trim();
                System.out.print("Fecha de inicio (aaaa-mm-dd): ");
                String inicio = sc.nextLine().trim();
                System.out.print("Fecha estimada de termino (aaaa-mm-dd): ");
                String fin = sc.nextLine().trim();

                if (folio.isEmpty() || titulo.isEmpty()) {
                    System.out.println("Error: el folio y el titulo son obligatorios.");
                } else if (academia.buscar(folio) != null) {
                    System.out.println("Error: ya existe un proyecto con el folio " + folio + ".");
                } else if (!Proyecto.esFechaValida(inicio) || !Proyecto.esFechaValida(fin)) {
                    System.out.println("Error: las fechas deben tener formato valido aaaa-mm-dd.");
                } else if (fin.compareTo(inicio) < 0) {
                    System.out.println("Error: la fecha estimada de termino no puede ser anterior a la de inicio.");
                } else {
                    Proyecto nuevo = new Proyecto(folio, titulo, inicio, fin, "activo");
                    if (academia.agregar(nuevo)) {
                        System.out.println("Proyecto registrado correctamente ("
                                + academia.getTotal() + "/" + academia.getCapacidad() + ").");
                    } else {
                        System.out.println("Error: no se pudo registrar el proyecto.");
                    }
                }
            } else if (opcion == 2) {
                Proyecto[] activos = academia.listarActivos();
                if (activos.length == 0) {
                    System.out.println("No hay proyectos activos.");
                } else {
                    System.out.println("Proyectos activos (" + activos.length + "):");
                    for (int i = 0; i < activos.length; i++) {
                        System.out.println("  " + activos[i]);
                    }
                }
            } else if (opcion == 3) {
                System.out.print("Folio a buscar: ");
                String folio = sc.nextLine().trim();
                Proyecto p = academia.buscar(folio);
                if (p == null) {
                    System.out.println("Error: no se encontro ningun proyecto con el folio " + folio + ".");
                } else {
                    System.out.println("Encontrado: " + p);
                }
            } else if (opcion == 4) {
                System.out.print("Folio: ");
                String folio = sc.nextLine().trim();
                System.out.print("Nuevo estado (activo/terminado): ");
                String estado = sc.nextLine().trim();
                if (!Proyecto.esEstadoValido(estado)) {
                    System.out.println("Error: estado no valido. Usa 'activo' o 'terminado'.");
                } else if (academia.cambiarEstado(folio, estado)) {
                    System.out.println("Estado actualizado correctamente.");
                } else {
                    System.out.println("Error: no se encontro ningun proyecto con el folio " + folio + ".");
                }
            } else if (opcion == 5) {
                System.out.print("Fecha de hoy (aaaa-mm-dd): ");
                String hoy = sc.nextLine().trim();
                int n = academia.actualizarTerminados(hoy);
                if (n < 0) {
                    System.out.println("Error: fecha invalida. Usa el formato aaaa-mm-dd.");
                } else {
                    System.out.println(n + " proyecto(s) pasaron a estado terminado.");
                }
            } else if (opcion == 6) {
                System.out.println(academia.generarReporteActivos());
            } else if (opcion != 0) {
                System.out.println("Error: opcion no valida. Elige entre 0 y 6.");
            }
        }

        System.out.println("Fin del programa.");
        sc.close();
    }
}
