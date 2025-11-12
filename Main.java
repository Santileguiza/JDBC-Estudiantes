import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        EstudianteDAO dao = new EstudianteDAO();

        int opcion;
        do {
            System.out.println("\n===== MENÚ ESTUDIANTES =====");
            System.out.println("1. Crear estudiante");
            System.out.println("2. Listar todos");
            System.out.println("3. Buscar por ID");
            System.out.println("4. Actualizar");
            System.out.println("5. Eliminar");
            System.out.println("0. Salir");
            System.out.print("Elegir opción: ");
            opcion = scan.nextInt();
            scan.nextLine(); // Limpia el buffer

            switch (opcion) {
                case 1 -> {
                    System.out.print("Nombre: ");
                    String nombre = scan.nextLine();
                    System.out.print("Apellido: ");
                    String apellido = scan.nextLine();
                    System.out.print("Edad: ");
                    int edad = scan.nextInt();
                    scan.nextLine();
                    System.out.print("Carrera: ");
                    String carrera = scan.nextLine();

                    dao.crear(new Estudiante(nombre, apellido, edad, carrera));
                }

                case 2 -> {
                    System.out.println("\n📋 Lista de estudiantes:");
                    dao.obtenerTodos().forEach(System.out::println);
                }

                case 3 -> {
                    System.out.print("Ingrese ID del estudiante: ");
                    int id = scan.nextInt();
                    Estudiante e = dao.obtenerPorId(id);
                    System.out.println(e != null ? e : "⚠️ Estudiante no encontrado.");
                }

                case 4 -> {
                    System.out.print("Ingrese ID del estudiante a actualizar: ");
                    int id = scan.nextInt();
                    scan.nextLine();

                    System.out.print("Nuevo nombre: ");
                    String nombre = scan.nextLine();
                    System.out.print("Nuevo apellido: ");
                    String apellido = scan.nextLine();
                    System.out.print("Nueva edad: ");
                    int edad = scan.nextInt();
                    scan.nextLine();
                    System.out.print("Nueva carrera: ");
                    String carrera = scan.nextLine();

                    Estudiante e = new Estudiante(nombre, apellido, edad, carrera);
                    e.setId(id);
                    dao.actualizar(e);
                }

                case 5 -> {
                    System.out.print("Ingrese ID del estudiante a eliminar: ");
                    int id = scan.nextInt();
                    dao.eliminar(id);
                }

                case 0 -> {
                    System.out.println("👋 Saliendo del programa...");
                    // Ya no es necesario cerrar la conexión manualmente
                }

                default -> System.out.println("⚠️ Opción inválida. Intente nuevamente.");
            }
        } while (opcion != 0);

        scan.close();
    }
}
