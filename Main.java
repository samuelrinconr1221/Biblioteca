import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        // --- REGISTRO DE USUARIO ---
        System.out.println("=== REGISTRO DE USUARIO ===");
        System.out.print("Tipo de usuario (1=Profesor, 2=Estudiante): ");
        int tipoUsuario = sc.nextInt();
        sc.nextLine();

        System.out.print("Ingrese su ID: ");
        int idUsuario = sc.nextInt();
        sc.nextLine();

        System.out.print("Ingrese su nombre: ");
        String nombreUsuario = sc.nextLine();

        Usuario usuarioActual;

        if (tipoUsuario == 1) {
            System.out.print("Ingrese la materia que dicta: ");
            String materia = sc.nextLine();
            usuarioActual = new Profesor(idUsuario, nombreUsuario, materia);
        } else {
            System.out.print("Ingrese la carrera: ");
            String carrera = sc.nextLine();
            usuarioActual = new Estudiante(idUsuario, nombreUsuario, carrera);
        }

        biblioteca.agregarUsuario(usuarioActual);

        // --- REGISTRO DE MATERIALES ---
        System.out.println("\n=== REGISTRO DE MATERIALES ===");
        System.out.print("¿Cuántos materiales desea agregar?: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\nMaterial #" + (i + 1));

            Material material = null;
            while (material == null) {
                System.out.print("Tipo (1=Libro, 2=Computador, 3=Cable HDMI): ");
                int tipoMaterial = sc.nextInt();
                sc.nextLine();

                System.out.print("Ingrese ID del material: ");
                int idMaterial = sc.nextInt();
                sc.nextLine();

                switch (tipoMaterial) {
                    case 1:
                        System.out.print("Ingrese el género del libro: ");
                        String generoLibro = sc.nextLine();
                        material = new Libro(idMaterial, generoLibro);
                        break;
                    case 2:
                        System.out.print("Ingrese la marca del computador: ");
                        String marcaPC = sc.nextLine();
                        material = new Computador(idMaterial, marcaPC);
                        break;
                    case 3:
                        material = new CableHdmi(idMaterial);
                        break;
                    default:
                        System.out.println("Tipo no válido, intente nuevamente.");
                }
            }

            biblioteca.agregarMaterial(material);
        }

        // --- MENÚ PRINCIPAL ---
        int opcion;
        do {
            System.out.println("\n--- MENÚ BIBLIOTECA ---");
            System.out.println("1. Ver usuarios");
            System.out.println("2. Ver materiales");
            System.out.println("3. Registrar préstamo");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            while (!sc.hasNextInt()) {
                System.out.println("Ingrese un número válido.");
                sc.next();
            }

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    biblioteca.mostrarUsuarios();
                    break;
                case 2:
                    biblioteca.mostrarMateriales();
                    break;
                case 3:
                    System.out.print("Ingrese ID del material: ");
                    int idMaterial = sc.nextInt();
                    sc.nextLine();

                    Material materialSel = null;
                    for (Material m : biblioteca.getMateriales()) {
                        if (m.getId() == idMaterial) {
                            materialSel = m;
                            break;
                        }
                    }

                    if (materialSel != null) {
                        if (materialSel instanceof CableHdmi && !(usuarioActual instanceof Profesor)) {
                            System.out.println("Solo los profesores pueden pedir cables HDMI.");
                        } else {
                            Prestamo nuevoPrestamo = new Prestamo(materialSel);
                            usuarioActual.agregarMaterial(nuevoPrestamo);
                            System.out.println("Préstamo registrado correctamente.");
                        }
                    } else {
                        System.out.println("Material no encontrado.");
                    }
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
