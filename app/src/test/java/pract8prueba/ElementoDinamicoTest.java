package pract8prueba;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Pruebas para ElementoDinamico usando una subclase que extiende Elemento
public class ElementoDinamicoTest {

    // Subclase de prueba: extiende Elemento (para heredar getX/getY/setPos)
    // e implementa la interfaz ElementoDinamico
    private static class DinamicoDummy extends Elemento implements ElementoDinamico {
        public DinamicoDummy(String id, int x, int y) {
            super(id, x, y);
        }

        @Override
        public void mover() {
            // movimiento sencillo: +1 en x e y
            setPos(getX() + 1, getY() + 1);
        }
    }

    @Test
    public void moverCambiaPosicion() {
        DinamicoDummy d = new DinamicoDummy("Dyn1", 0, 0);
        d.mover(); // debería incrementar las coordenadas
        assertEquals(1, d.getX());
        assertEquals(1, d.getY());
    }

    @Test
    public void setPosYToStringFuncionan() {
        DinamicoDummy d = new DinamicoDummy("Dyn2", 5, 10);
        d.setPos(7, 9);
        assertEquals(7, d.getX());
        assertEquals(9, d.getY());

        String s = d.toString();
        assertTrue(s.contains("Dyn2") || s.contains("Elemento"));
    }
}
