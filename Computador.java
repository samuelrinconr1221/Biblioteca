public class Computador extends Material {
    private String marca;

    public Computador(int id, String marca) {
        super(id, "Computador");
        this.marca = marca;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Marca: " + marca);
    }
}
