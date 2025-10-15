package pract8prueba;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class NivelTest {

    @Test
    public void moverElementosDinamicosInvocaMoverEnTodos() {
        Inventario inv = new Inventario("InvNivel");
        Nivel nivel = new Nivel("TestNivel", 500, 400, inv);

        Personaje p = new Personaje("Heroe01", 0, 0, 5, 0, 50);
        Utileria u = new Utileria("Caja01", 100, 100, -3, 2);

        nivel.agregarElementoDinamico(p);
        nivel.agregarElementoDinamico(u);

        nivel.moverElementosDinamicos();

        assertEquals(5, p.getX());
        assertEquals(0, p.getY());

        assertEquals(97, u.getX());
        assertEquals(102, u.getY());
    }
}
