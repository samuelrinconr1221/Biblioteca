public class Estudiante extends Usuario {
    private String carrera;

    public Estudiante(int id, String nombre, String carrera) {
        super(id, nombre);
        this.carrera = carrera;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("\n--- estudiante ---");
        System.out.println("id: " + getId() + " | nombre: " + getNombre() + " | carrera: " + carrera);
        super.mostrarPrestamos();
    }
}
