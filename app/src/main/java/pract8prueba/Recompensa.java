package pract8prueba;
// Recompensa es inventariable (monedas, perks, etc)
public class Recompensa extends Elemento implements Inventariable {
    private String tipo;
    private int valor;
    private Inventario inventario;

    public Recompensa(String id, String tipo, int valor, int x, int y, Inventario inventario) {
        super(id, x, y);
        this.tipo = tipo;
        this.valor = valor;
        this.inventario = inventario;
    }

    @Override
    public void registrar() {
        if (inventario != null) inventario.agregar(this);
    }

    @Override
    public void borrar() {
        if (inventario != null) inventario.remover(this);
    }

    @Override
    public String toString() {
        return super.toString() + " tipo=" + tipo + " valor=" + valor;
    }
}
