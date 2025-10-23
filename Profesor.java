public class Profesor extends Usuario {
    private String materia;

    public Profesor(int id, String nombre, String materia) {
        super(id, nombre);
        this.materia = materia;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("\n--- profesor ---");
        System.out.println("id: " + getId() + " | nombre: " + getNombre() + " | materia: " + materia);
        super.mostrarPrestamos(); // ahora funciona correctamente
    }
}
