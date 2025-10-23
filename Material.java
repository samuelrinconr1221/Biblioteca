public class Material {
    private int id;
    private String tipo;

    public Material(int id, String tipo) {
        this.id = id;
        this.tipo = tipo;
    }

    public void mostrarInfo() {
        System.out.println("ID: " + id + " | Tipo: " + tipo);
    }

    public int getId() {
        return id;
    }

    public String getTipo() {
        return tipo;
    }
}
