package actividad6;

public class Calificacion {

    private int id;
    private String nombreEstudiante;
    private String materia;
    private double calificacion;

    public Calificacion(int id, String nombreEstudiante,
            String materia, double calificacion) {

        this.id = id;
        this.nombreEstudiante = nombreEstudiante;
        this.materia = materia;
        this.calificacion = calificacion;
    }

    public int getId() {
        return id;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public String getMateria() {
        return materia;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }
}