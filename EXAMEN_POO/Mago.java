public class Mago extends Personaje {
    String nombre, raza;
    int edad, nivel;
    protected String tipoMagia;
    protected int mana=0;

    public Mago(String nombre, String raza, int edad, int nivel, String tipoMagia, int mana){
        super(nombre, raza, edad, nivel);
        this.tipoMagia=tipoMagia;
        this.mana=mana;
    }

    public void lanzarHechizo(){
        System.out.println("EL MAGO "+this.nombre+" LANZA UN HECHIZO DE TIPO "+this.tipoMagia);
        this.mana = this.mana-10;
    }

    public void mostrarMana(){
        System.out.println("MANA ACTUAL: "+this.mana);
    }

    public void recargarMana(){
        this.mana = this.mana+20;
    }


}
