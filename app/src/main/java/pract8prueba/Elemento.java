package pract8prueba;
//clase base para varios elementos del nivel
public abstract class Elemento {
    protected String id;
    protected int x;
    protected int y;

    public Elemento(String id, int x, int y){
        this.id = id;
        this.x = x;
        this.y = y;
    }

    public String getId() { return id; }
    public int getX() { return x; }
    public int getY() { return y; }

    public void setPos(int x, int y) {this.x = x; this.y = y; }

    public String obtenerPos(){
        return "(" + x + ", " + y + ")";
    }

    @Override
    public String toString(){
        return this.getClass().getSimpleName() + " " + id + "pos=" + obtenerPos();
    }
}   