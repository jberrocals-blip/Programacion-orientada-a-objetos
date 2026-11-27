package ejercicio4;

public class EquipoMaratonProgramacion {

    String nombreEquipo;
    String universidad;
    String lenguajeProgramacion;
    Programador[] programadores;
    int tamanoEquipo;

    public EquipoMaratonProgramacion(
            String nombreEquipo,
            String universidad,
            String lenguajeProgramacion) {

        this.nombreEquipo = nombreEquipo;
        this.universidad = universidad;
        this.lenguajeProgramacion = lenguajeProgramacion;

        tamanoEquipo = 0;

        programadores = new Programador[3];
    }

    public boolean estaLleno() {

        return tamanoEquipo == programadores.length;
    }

    public void anadir(Programador programador) throws Exception {

        if (estaLleno()) {

            throw new Exception(
                    "El equipo está completo. No se pudo agregar programador."
            );
        }

        programadores[tamanoEquipo] = programador;

        tamanoEquipo++;
    }

    public static void validarCampo(String campo) throws Exception {

        for (int j = 0; j < campo.length(); j++) {

            char c = campo.charAt(j);

            if (Character.isDigit(c)) {

                throw new Exception(
                        "El nombre no puede tener dígitos."
                );
            }
        }

        if (campo.length() > 20) {

            throw new Exception(
                    "La longitud no debe ser superior a 20 caracteres."
            );
        }
    }

    public String obtenerInformacion() {

        String resultado =
                "Nombre del equipo: " + nombreEquipo
                + "\nUniversidad: " + universidad
                + "\nLenguaje: " + lenguajeProgramacion
                + "\n\nProgramadores:\n";

        for (int i = 0; i < tamanoEquipo; i++) {

            resultado += (i + 1) + ". "
                    + programadores[i].obtenerInformacion()
                    + "\n";
        }

        return resultado;
    }
}