package pract8prueba;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class UtileriaTest {

    @Test
    public void moverCambiaPosicionYDestruyeMarcaInactivo() {
        Utileria u = new Utileria("Caja01", 10, 10, 1, -1);
        u.mover();
        assertEquals(11, u.getX());
        assertEquals(9, u.getY());

        u.destruye();
        // después de destruir, llamar mover no debe cambiar la posición
        u.mover();
        assertEquals(11, u.getX());
        assertEquals(9, u.getY());
    }
}
