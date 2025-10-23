import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Usuario> usuarios;
    private ArrayList<Material> materiales;

    public Biblioteca() {
        usuarios = new ArrayList<>();
        materiales = new ArrayList<>();
    }

    public void agregarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void agregarMaterial(Material material) {
        materiales.add(material);
    }

    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    public ArrayList<Material> getMateriales() {
        return materiales;
    }

    public void mostrarUsuarios() {
        System.out.println("\n--- USUARIOS ---");
        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados.");
        } else {
            for (Usuario u : usuarios) {
                u.mostrarInfo();
            }
        }
    }

    public void mostrarMateriales() {
        System.out.println("\n--- MATERIALES ---");
        if (materiales.isEmpty()) {
            System.out.println("No hay materiales registrados.");
        } else {
            for (Material m : materiales) {
                m.mostrarInfo();
                System.out.println();
            }
        }
    }
}
