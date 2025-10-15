package pract8prueba;
public class Main {
    public static void main(String[] args) {
        // Crear inventario y nivel
        Inventario inv = new Inventario("InvPrincipal");
        Nivel nivel = new Nivel("Nivel 1", 800, 600, inv);

        // Crear obstáculos y checkpoints
        Obstaculo piedra = new Obstaculo("Piedra01", 100, 200, 40, 40);
        CheckPoint cp1 = new CheckPoint("CP01", 50, 40);

        nivel.agregarObstaculo(piedra);
        nivel.agregarCheckPoint(cp1);

        // Crear objetos inventariables (se pasan con referencia al inventario)
        Arma espada = new Arma("Arma01", "Espada", 10, 10, 10, inv);
        Recompensa moneda = new Recompensa("Rec01", "Moneda", 100, 15, 15, inv);

        // Registrar en inventario (uso de la interfaz Inventariable)
        espada.registrar();
        moneda.registrar();

        inv.listar();

        // Crear elementos dinámicos
        Personaje heroe = new Personaje("Heroe01", 0, 0, 3, 0, 100);
        Utileria caja = new Utileria("Caja01", 200, 200, -2, 0);

        nivel.agregarElementoDinamico(heroe);
        nivel.agregarElementoDinamico(caja);

        // Mostrar estado inicial
        System.out.println("\nEstado inicial del nivel:");
        System.out.println(nivel);

        // Invocar mover() de todos los dinámicos (polimorfismo)
        nivel.moverElementosDinamicos();

        // Mostrar estado después de mover
        System.out.println("\nEstado después de mover:");
        System.out.println(nivel);

        // Ejemplo de destrucción y daño
        heroe.recibirDaño(50);
        heroe.recibirDaño(60); // esto debería destruir al héroe

        // Destruir la utilería manualmente
        caja.destruye();
    }
}
