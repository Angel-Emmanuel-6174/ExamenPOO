public class Personaje {
    private String nombre, raza;
    private int edad, nivel;
    int personajes=0;
    
    public String setNombre(String nombre){
        return nombre;
    }

    public String setRaza(String raza){
        return raza;
    }

    public int setEdad(int edad){
        return edad;
    }

    public int setNivel(int nivel){
        return nivel;
    }

    public void getNombre(String nombre){
        this.nombre = nombre;
    }

    public void getRaza(String raza){
        this.raza = raza;
    }

    public void getEdad(int edad){
        this.edad = edad;
    }

    public void getNivel(int nivel){
        this.nivel = nivel;
    }

    public Personaje(String nombre, String raza, int edad, int nivel){
        this.nombre = nombre;
        this.raza = raza;
        this.edad = edad;
        this.nivel = nivel;
       
    }

    public int totalPersonajes(){
        this.personajes = this.personajes+1;
        return this.personajes;
    }

    public void mostrarInfo(){
        System.out.println("NOMBRE: "+this.nombre);
        System.out.println("RAZA: "+this.raza);
        System.out.println("EDAD: "+this.edad);
        System.out.println("NIVEL: "+this.nivel);
    }

    public void saludar(){
        System.out.println("EL PERSONAJE "+this.nombre+" SALUDA AL REINO");
    }

    public void subirNivel(){
        this.nivel = this.nivel + 1;
    }

    public void entrenar(int nivelActual){
        this.nivel = this.nivel + 2;
    }


}
