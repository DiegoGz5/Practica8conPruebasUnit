package pract8prueba;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ArmaTest {

    @Test
    public void registrarYBorrarNoLanzaExcepciones() {
        Inventario inv = new Inventario("InvArmaTest");
        Arma arma = new Arma("ArmaT1", "EspadaTest", 15, 5, 5, inv);

        // Registrar y borrar varias veces (no debe lanzar)
        arma.registrar();
        arma.borrar();
        arma.borrar(); // segundo borrado no debe producir error
    }

    @Test
    public void atributosYToStringCorrectos() {
        Inventario inv = new Inventario("InvArmaTest2");
        Arma arma = new Arma("ArmaT2", "Hacha", 20, 2, 3, inv);

        assertEquals("ArmaT2", arma.getId());
        assertEquals(2, arma.getX());
        assertEquals(3, arma.getY());
        assertTrue(arma.toString().contains("Hacha") || arma.toString().contains("pot=") );
    }
}
