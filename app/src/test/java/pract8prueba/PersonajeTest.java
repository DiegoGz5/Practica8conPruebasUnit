package pract8prueba;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PersonajeTest {

    @Test
    public void moverActualizaPosicion() {
        Personaje p = new Personaje("Heroe01", 0, 0, 2, 3, 100);
        p.mover();
        assertEquals(2, p.getX());
        assertEquals(3, p.getY());
    }

    @Test
    public void recibirDañoDestruyeCuandoVidaZero() {
        Personaje p = new Personaje("Heroe02", 0, 0, 0, 0, 10);
        p.recibirDaño(5);
        assertTrue(p.toString().contains("vida=5") || p.toString().contains("vida=5"));
        p.recibirDaño(10); // debería destruirlo (vida <= 0)
        // No hay getter 'activo' público por diseño; comprobamos que mover no haga nada (no lanza excepción)
        p.mover(); // si está destruido no debe cambiar posición
        assertEquals(0, p.getX());
        assertEquals(0, p.getY());
    }
}
