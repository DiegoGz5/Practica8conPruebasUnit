package pract8prueba;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DestruibleTest {

    @Test
    public void utileriaDestruidaNoSeMueve() {
        // Utileria implementa Destruible y su mover() respeta el flag activo
        Utileria u = new Utileria("CajaD", 10, 10, 2, 3);

        // movimiento normal
        u.mover();
        assertEquals(12, u.getX());
        assertEquals(13, u.getY());

        // destruir y probar que mover ya no cambia la posición
        u.destruye();
        u.mover(); // no debe cambiar porque quedó inactiva
        assertEquals(12, u.getX());
        assertEquals(13, u.getY());
    }

    @Test
    public void personajeDestruidoNoSeMueve() {
        // Personaje implementa Destruible y mover() respeta el flag activo
        Personaje p = new Personaje("NpcD", 0, 0, 5, 0, 10);

        // mover una vez
        p.mover();
        assertEquals(5, p.getX());
        assertEquals(0, p.getY());

        // destruir directamente y comprobar que mover ya no tiene efecto
        p.destruye();
        p.mover();
        assertEquals(5, p.getX());
        assertEquals(0, p.getY());
    }
}
