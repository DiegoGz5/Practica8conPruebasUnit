package pract8prueba;
// CheckPoint estático; puede guardar estado o posicion
public class CheckPoint extends Elemento {
    public CheckPoint(String id, int x, int y) {
        super(id, x, y);
    }

    public void guardarEstado() {
        System.out.println("Checkpoint " + id + " guarda estado en " + obtenerPos());
    }
}
