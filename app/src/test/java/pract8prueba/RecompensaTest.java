package pract8prueba;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RecompensaTest {

    @Test
    public void registrarYBorrarRecompensaFunciona() {
        Inventario inv = new Inventario("InvRecTest");
        Recompensa rec = new Recompensa("RecT1", "MonedaTest", 50, 7, 8, inv);

        rec.registrar();
        rec.borrar();
        rec.borrar(); // no debe lanzar
    }

    @Test
    public void atributosRecompensaCorrectos() {
        Inventario inv = new Inventario("InvRecTest2");
        Recompensa rec = new Recompensa("RecT2", "Gema", 200, 0, 1, inv);

        assertEquals("RecT2", rec.getId());
        assertEquals(0, rec.getX());
        assertEquals(1, rec.getY());
        assertTrue(rec.toString().contains("Gema") || rec.toString().contains("valor="));
    }
}
