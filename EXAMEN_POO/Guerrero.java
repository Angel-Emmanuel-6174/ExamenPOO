public class Guerrero extends Personaje{
    String nombre, raza;
    int edad, nivel;
    protected String arma;
    protected int fuerza=0;

    public Guerrero(String nombre, String raza, int edad, int nivel, String arma, int fuerza){
        super(nombre, raza, edad, nivel);
        this.arma = arma;
        this.fuerza = fuerza;
    }

    public void atacar(){
        System.out.println("EL GUERRERO "+this.nombre+" ATACA CON SU"+this.arma);
    }

    public void entrenarFuerza(){
        this.fuerza = this.fuerza+5;
    }

    public void mostrarFuerza(){
        System.out.println("FUERZA: "+this.fuerza);
    }

}
