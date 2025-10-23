import java.util.Scanner;

public class Prestamo {
    private Material material;
    private String fechaPrestamo;

    public Prestamo(Material material) {
        this.material = material;
        leerFechaPrestamo();
    }

    private void leerFechaPrestamo() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la fecha del préstamo (dd/mm/aaaa): ");
        fechaPrestamo = sc.nextLine();
        System.out.println("Recuerde: tiene 10 días para devolver el material.\n");
    }

    public void mostrarInfo() {
        System.out.println("Material prestado: " + material.getTipo());
        System.out.println("Fecha del préstamo: " + fechaPrestamo);
    }
}
