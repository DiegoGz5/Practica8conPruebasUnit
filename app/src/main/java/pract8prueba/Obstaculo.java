package pract8prueba;
public class Obstaculo extends Elemento {
    private int ancho;
    private int alto;

    public Obstaculo(String id, int x, int y, int ancho, int alto){
        super(id, x, y);
        this.ancho=ancho;
        this.alto=alto;
    }
    @Override
    public String toString(){
        return super.toString() + "tam=(" + ancho + "x" + alto + ")";
    }
}
