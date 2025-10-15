package pract8prueba;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CheckPointTest {

    @Test
    public void guardarEstadoNoLanzaYToStringContienePos() {
        CheckPoint cp = new CheckPoint("CP_TEST", 3, 4);

        // guardarEstado solo imprime; comprobamos que no lanza excepción
        cp.guardarEstado();

        String s = cp.toString();
        assertTrue(s.contains("CP_TEST"));
        assertTrue(s.contains("(3, 4)") || s.contains("pos=") || s.contains("3"));
    }

    @Test
    public void moverNoExisteEnCheckpoint() {
        // CheckPoint no implementa mover; solo comprobamos atributos y setPos
        CheckPoint cp = new CheckPoint("CP2", 0, 0);
        cp.setPos(9, 9);
        assertEquals(9, cp.getX());
        assertEquals(9, cp.getY());
    }
}
