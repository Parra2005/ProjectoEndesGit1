public class Persona {
    private String nombre:
    private String apellios:
    private int edad:

    public Persona(String nombre, String apellios, int edad) {
        this.nombre = nombre;
        this.apellios = apellios;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellios() {
        return apellios;
    }

    public void setApellios(String apellios) {
        this.apellios = apellios;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
}
