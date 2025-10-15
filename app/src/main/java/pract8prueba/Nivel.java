package pract8prueba;
import java.util.ArrayList;
import java.util.List;

// Nivel agrupa inventario, checkpoints, obstaculos y elementos dinámicos
public class Nivel {
    private String nombre;
    private int ancho;
    private int alto;

    private Inventario inventario;
    private List<Obstaculo> obstaculos;
    private List<CheckPoint> checkpoints;
    private List<ElementoDinamico> dinamicos;

    public Nivel(String nombre, int ancho, int alto, Inventario inventario) {
        this.nombre = nombre;
        this.ancho = ancho;
        this.alto = alto;
        this.inventario = inventario;
        this.obstaculos = new ArrayList<>();
        this.checkpoints = new ArrayList<>();
        this.dinamicos = new ArrayList<>();
    }

    public void agregarObstaculo(Obstaculo o) { obstaculos.add(o); }
    public void agregarCheckPoint(CheckPoint c) { checkpoints.add(c); }
    public void agregarElementoDinamico(ElementoDinamico e) { dinamicos.add(e); }

    public Inventario getInventario() { return inventario; }

    // Método clave de la práctica: invocar mover() de todos los dinámicos (polimorfismo)
    public void moverElementosDinamicos() {
        System.out.println("Moviendo elementos dinámicos del nivel '" + nombre + "':");
        for (ElementoDinamico e : dinamicos) {
            e.mover();
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nivel ").append(nombre).append(" (").append(ancho).append("x").append(alto).append(")\n");
        sb.append(" Inventario: ").append(inventario != null ? "sí" : "no").append("\n");
        sb.append(" Obstáculos:\n");
        for (Obstaculo o : obstaculos) sb.append("  - ").append(o).append("\n");
        sb.append(" CheckPoints:\n");
        for (CheckPoint c : checkpoints) sb.append("  - ").append(c).append("\n");
        sb.append(" Elementos dinámicos:\n");
        for (ElementoDinamico d : dinamicos) sb.append("  - ").append(d).append("\n");
        return sb.toString();
    }
}
