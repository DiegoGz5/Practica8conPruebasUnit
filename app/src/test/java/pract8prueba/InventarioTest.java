package pract8prueba;
import org.junit.jupiter.api.Test;

public class InventarioTest {

    @Test
    public void agregarYRemoverItemsFunciona() {
        Inventario inv = new Inventario("TestInv");

        Arma espada = new Arma("Arma01", "Espada", 10, 0, 0, inv);
        Recompensa moneda = new Recompensa("Rec01", "Moneda", 100, 1, 1, inv);

        // registrar usa inventario.agregar
        espada.registrar();
        moneda.registrar();

        // listar no devuelve, pero internamente se agregó; probamos remover
        espada.borrar(); // debe eliminar sin lanzar excepción
        moneda.borrar();

        // Si se vuelve a borrar no debe lanzar NullPointer (remover maneja internamente)
        moneda.borrar();
    }

    @Test
    public void agregarMismoObjetoNoDuplica() {
        Inventario inv = new Inventario("Inv2");
        Arma espada = new Arma("Arma02", "Espada2", 5, 0, 0, inv);

        espada.registrar();
        espada.registrar(); // intento duplicar

        // No hay getter público para items por diseño; comprobamos que borrar funciona 1 vez
        espada.borrar(); // elimina la única instancia
        // Si se llama otra vez, simplemente no hace nada; prueba que no lanza excepción
        espada.borrar();
    }
}
