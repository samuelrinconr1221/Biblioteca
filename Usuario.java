import java.util.ArrayList;

public class Usuario {
    private final int id;
    private final String nombre; 
    private final ArrayList<Prestamo> prestamos; 

    public Usuario(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.prestamos = new ArrayList<>();
    }

    public void agregarMaterial(Prestamo prestamo) {
        prestamos.add(prestamo);
    }

    public void mostrarPrestamos() {
        if (prestamos.isEmpty()) {
            System.out.println("  sin prestamos registrados.");
        } else {
            System.out.println("  prestamos:");
            for (Prestamo p : prestamos) {
                p.mostrarInfo();
            }
        }
    }

    public void mostrarInfo() {
        System.out.println("id: " + id + " | nombre: " + nombre);
        mostrarPrestamos();
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public ArrayList<Prestamo> getPrestamos() { return prestamos; }
}
