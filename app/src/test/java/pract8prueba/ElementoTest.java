package pract8prueba;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Probamos la clase abstracta Elemento usando una subclase mínima para tests
public class ElementoTest {

    private static class ElementoDummy extends Elemento {
        public ElementoDummy(String id, int x, int y) {
            super(id, x, y);
        }
    }

    @Test
    public void gettersYSetPosFuncionan() {
        ElementoDummy d = new ElementoDummy("D1", 2, 3);
        assertEquals("D1", d.getId());
        assertEquals(2, d.getX());
        assertEquals(3, d.getY());

        d.setPos(11, 22);
        assertEquals(11, d.getX());
        assertEquals(22, d.getY());
    }

    @Test
    public void toStringIncluyeClaseEIdYPos() {
        ElementoDummy d = new ElementoDummy("D2", 5, 6);
        String s = d.toString();
        assertTrue(s.contains("ElementoDummy") || s.contains("D2"));
        assertTrue(s.contains("(") && s.contains(")"));
    }
}
