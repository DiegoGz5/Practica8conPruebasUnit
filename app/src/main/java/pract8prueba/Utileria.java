package pract8prueba;
//objeto que se mueve
public class Utileria extends Elemento implements ElementoDinamico, Destruible{
    private int velX;
    private int velY;
    private boolean activo = true;

    public Utileria(String id, int x, int y, int velX, int velY){
        super(id, x, y);
        this.velX=velX;
        this.velY=velY;
    }

    @Override
    public void mover() {
    if (!activo) return; 
    x += velX;
    y += velY;
      System.out.println(id + " (utilería) se movió a " + obtenerPos());
    }

    @Override
    public void destruye(){
    activo=false;
    System.out.println(id + "(utilería) fue destruída");
    } 

    @Override
    public String toString(){
        return super.toString() + "vel=(" + velX + "," + velY + ") activo=" + activo;
    }
}
