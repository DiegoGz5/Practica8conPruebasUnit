package pract8prueba;
// Personaje jugable o NPC: se mueve y puede destruirse
public class Personaje extends Elemento implements ElementoDinamico, Destruible {
    private int velX;
    private int velY;
    private int vida;
    private boolean activo = true;

    public Personaje(String id, int x, int y, int velX, int velY, int vida) {
        super(id, x, y);
        this.velX = velX;
        this.velY = velY;
        this.vida = vida;
    }

    @Override
    public void mover() {
        if (!activo) return;
        x += velX;
        y += velY;
        System.out.println(id + " (personaje) se movió a " + obtenerPos());
    }

    @Override
    public void destruye() {
        activo = false;
        System.out.println(id + " (personaje) fue destruido.");
    }

    public void recibirDaño(int daño) {
        vida -= daño;
        System.out.println(id + " recibe " + daño + " de daño. Vida=" + vida);
        if (vida <= 0) destruye();
    }

    @Override
    public String toString() {
        return super.toString() + " vel=(" + velX + "," + velY + ") vida=" + vida + " activo=" + activo;
    }
}
