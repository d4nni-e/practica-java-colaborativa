public class Persona {
    private long cedula;
    private String nombre;
    private String apellido;
    private int edad;

    public Persona() {
    }

    public Persona(long cedula, String nombre, String apellido, int edad) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;

    }

    public Persona(long cedula, String apellido, String nombre) {
        this.cedula = cedula;
        this.apellido = apellido;
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public int getEdad() {
        return edad;
    }

    public long getCedula() {
        return cedula;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String saludar(){
        return "Hola soy " + nombre;
    }

    public void corer() {
        System.out.println("Corriendo");;
    }

    public void comer() {
        System.out.println("Estoy comiendo");
    }

    public String estudiar(boolean bool){
        if(bool){
            return "Ganar programacion";
        }
        else{
            return "Perder programacion";
        }
    }

    public String estudiar(){
        return "Estoy estudiando";
    }



    @Override
    public String toString() {
        return "Persona{" +
                "cedula=" + cedula +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", edad=" + edad +
                '}';
    }
}
