public class Main {
    public static void main(String[] args){
        PedirDatos pd = new PedirDatos();
        String nombre, raza;
        int edad, nivel, total=0;
        int opc=0;
        do { 
            opc = pd.pedirEntero("1.CREAR MAGO\n2.CREAR GUERRERO\n3.MOSTRAL TOTAL DE PERSONAJES", 1, 4);
            switch(opc){
                case 1:
                    nombre = pd.pedirCadna("INGRESE EL NOMBRE: ");
                    raza = pd.pedirCadna("INGRESE LA RAZA: ");
                    edad = pd.pedirEntero("INGRESE LA EDAD: ");
                    nivel = pd.pedirEntero("INGRESE EL NIVEL: ");
                    String tipoMagia = pd.pedirCadna("INGRESE EL TIPO DE MAGIA: ");
                    int mana = pd.pedirEntero("INGRESE EL MANA: ");
                    Mago mago1 = new Mago(nombre, raza, edad, nivel, tipoMagia, mana);
                    mago1.mostrarInfo();
                    mago1.saludar();
                    mago1.lanzarHechizo();
                    mago1.mostrarMana();
                    total++;
                break;
                case 2:
                    nombre = pd.pedirCadna("INGRESE EL NOMBRE: ");
                    raza = pd.pedirCadna("INGRESE LA RAZA: ");
                    edad = pd.pedirEntero("INGRESE LA EDAD: ");
                    nivel = pd.pedirEntero("INGRESE EL NIVEL: ");
                    String arma = pd.pedirCadna("INGRESE EL TIPO DE MAGIA: ");
                    int fuerza = pd.pedirEntero("INGRESE EL MANA: ");
                    Guerrero guerrero1 = new Guerrero(nombre, raza, edad, nivel, arma, fuerza);
                    guerrero1.mostrarInfo();
                    guerrero1.saludar();
                    guerrero1.atacar();
                    guerrero1.entrenarFuerza();
                    guerrero1.mostrarFuerza();
                    total++;
                break;
                case 3:
                    System.out.println("NUMERO DE PERSONAJES: "+total);
                break;
            }
        } while (opc!=4);

    }
}
