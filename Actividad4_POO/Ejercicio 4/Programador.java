package ejercicio4;

public class Programador {

    String nombre;
    String apellidos;

    public Programador(String nombre, String apellidos) {

        this.nombre = nombre;
        this.apellidos = apellidos;
    }

    public String obtenerInformacion() {

        return nombre + " " + apellidos;
    }
}