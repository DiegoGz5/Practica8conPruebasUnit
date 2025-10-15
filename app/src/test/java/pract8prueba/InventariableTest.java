package pract8prueba;
import org.junit.jupiter.api.Test;


public class InventariableTest {

    @Test
    public void armasYRecompensasImplementanInventariable() {
        Inventario inv = new Inventario("Inv3");
        Inventariable a = new Arma("A1", "Hacha", 8, 0,0, inv);
        Inventariable r = new Recompensa("R1", "Gema", 50, 0,0, inv);

        // Solo comprobamos que no haya ClassCastException y que métodos existan
        a.registrar();
        r.registrar();
        a.borrar();
        r.borrar();
    }
}
