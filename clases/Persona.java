package clases;
public class Persona {
    // ATRIBUTOS
    private String nombre;
    private int edad;

    // CONSTRUCTOR
    public Persona(String nombre, int edad){

    this.nombre = nombre;
    this.edad = edad;
    }

    //METODOS
    public String getNombre() {
    return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) { 
        this.edad = edad;
    }

    //METODO PARA MOSTRAR INFO
    public void despliegaInformacion(){
        System.out.println("Nombre: " + this.nombre + " , Edad: " + this.edad);
    }
}
