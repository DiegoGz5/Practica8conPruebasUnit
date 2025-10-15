package pract8prueba;
// Arma es inventariable
public class Arma extends Elemento implements Inventariable {
    private String nombre;
    private int potencia;
    private Inventario inventario; // referencia al inventario donde registrarse

    public Arma(String id, String nombre, int potencia, int x, int y, Inventario inventario) {
        super(id, x, y);
        this.nombre = nombre;
        this.potencia = potencia;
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
        return super.toString() + " nombre=" + nombre + " pot=" + potencia;
    }
}
