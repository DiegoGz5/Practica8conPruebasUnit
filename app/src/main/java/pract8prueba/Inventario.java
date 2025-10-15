package pract8prueba;
import java.util.ArrayList;
import java.util.List;

// Inventario guarda objetos Inventariable
public class Inventario {
    private String id;
    private List<Inventariable> items;

    public Inventario(String id) {
        this.id = id;
        this.items = new ArrayList<>();
    }

    public void agregar(Inventariable item) {
        if (!items.contains(item)) {
            items.add(item);
            System.out.println("Inventario " + id + ": agregado -> " + item);
        }
    }

    public void remover(Inventariable item) {
        if (items.remove(item)) {
            System.out.println("Inventario " + id + ": eliminado -> " + item);
        }
    }

    public void listar() {
        System.out.println("Contenido inventario " + id + ":");
        if (items.isEmpty()) {
            System.out.println("  (vacío)");
        } else {
            for (Inventariable it : items) {
                System.out.println("  - " + it);
            }
        }
    }
}
