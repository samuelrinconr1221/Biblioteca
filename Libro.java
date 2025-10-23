public class Libro extends Material {
    private String genero;

    public Libro(int id, String genero) {
        super(id, "Libro");
        this.genero = genero;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Género: " + genero);
    }
}
