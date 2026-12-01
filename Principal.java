import java.util.Scanner;

// Menú para usar el programa. Aquí se registran proyectos,
// se consultan los activos y se actualizan sus estados.
public class Principal {

    public static void main(String[] args) {
        Academia academia = new Academia();

        // Tres proyectos de ejemplo, ya registrados
        academia.agregar(new Proyecto("PROY-001", "Sistema de control de asistencia",
                "2026-01-15", "2026-06-30", "terminado"));
        academia.agregar(new Proyecto("PROY-002", "Plataforma de tutorías en línea",
                "2026-02-01", "2027-02-28", "activo"));
        academia.agregar(new Proyecto("PROY-003", "App de seguimiento de egresados",
                "2026-03-10", "2027-05-15", "activo"));

        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n--- ACADEMIA DE INGENIERÍA ---");
            System.out.println("1. Registrar proyecto");
            System.out.println("2. Ver proyectos activos");
            System.out.println("3. Buscar proyecto por folio");
            System.out.println("4. Cambiar estado de un proyecto");
            System.out.println("5. Actualizar terminados por fecha");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            if (opcion == 1) {
                System.out.print("Folio: ");
                String folio = sc.nextLine();
                System.out.print("Título: ");
                String titulo = sc.nextLine();
                System.out.print("Fecha de inicio (aaaa-mm-dd): ");
                String inicio = sc.nextLine();
                System.out.print("Fecha estimada de término (aaaa-mm-dd): ");
                String fin = sc.nextLine();
                Proyecto nuevo = new Proyecto(folio, titulo, inicio, fin, "activo");
                if (academia.agregar(nuevo)) {
                    System.out.println("Proyecto registrado.");
                } else {
                    System.out.println("No se pudo registrar. Revisa el folio o el cupo.");
                }
            } else if (opcion == 2) {
                Proyecto[] activos = academia.listarActivos();
                if (activos.length == 0) {
                    System.out.println("No hay proyectos activos.");
                } else {
                    System.out.println("Proyectos activos:");
                    for (int i = 0; i < activos.length; i++) {
                        System.out.println(activos[i]);
                    }
                }
            } else if (opcion == 3) {
                System.out.print("Folio a buscar: ");
                String folio = sc.nextLine();
                Proyecto p = academia.buscar(folio);
                if (p == null) {
                    System.out.println("No se encontró ningún proyecto con ese folio.");
                } else {
                    System.out.println(p);
                }
            } else if (opcion == 4) {
                System.out.print("Folio: ");
                String folio = sc.nextLine();
                System.out.print("Nuevo estado (activo/terminado): ");
                String estado = sc.nextLine();
                if (academia.cambiarEstado(folio, estado)) {
                    System.out.println("Estado actualizado.");
                } else {
                    System.out.println("No se encontró ningún proyecto con ese folio.");
                }
            } else if (opcion == 5) {
                System.out.print("Fecha de hoy (aaaa-mm-dd): ");
                String hoy = sc.nextLine();
                int n = academia.actualizarTerminados(hoy);
                System.out.println(n + " proyecto(s) pasaron a terminado.");
            } else if (opcion != 0) {
                System.out.println("Opción no válida.");
            }
        }

        System.out.println("Fin del programa.");
        sc.close();
    }
}
