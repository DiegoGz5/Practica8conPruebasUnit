package pract8prueba;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ObstaculoTest {

    @Test
    public void constructorYToString() {
        Obstaculo o = new Obstaculo("PiedraT", 10, 20, 30, 40);

        assertEquals("PiedraT", o.getId());
        assertEquals(10, o.getX());
        assertEquals(20, o.getY());
        assertTrue(o.toString().contains("tam=("));
    }

    @Test
    public void setPosCambiaPosicion() {
        Obstaculo o = new Obstaculo("BloqueT", 1, 1, 5, 5);
        o.setPos(50, 60);
        assertEquals(50, o.getX());
        assertEquals(60, o.getY());
    }
}
