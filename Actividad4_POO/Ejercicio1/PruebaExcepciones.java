package ejercicio1;

public class PruebaExcepciones {

    public String ejecutarPrueba() {

        String resultado = "";

        // Primer bloque try
        try {
            resultado += "Ingresando al primer try\n";

            double divisor = 0;
            double cociente = 10000 / divisor;

            resultado += "Después de la división\n";

        } catch (ArithmeticException e) {

            resultado += "División por cero\n";

        } finally {

            resultado += "Ingresando al primer finally\n";
        }

        // Segundo bloque try
        try {
            resultado += "Ingresando al segundo try\n";

            Object objeto = null;
            objeto.toString();

            resultado += "Imprimiendo objeto\n";

        } catch (ArithmeticException e) {

            resultado += "División por cero\n";

        } catch (Exception e) {

            resultado += "Ocurrió una excepción\n";

        } finally {

            resultado += "Ingresando al segundo finally\n";
        }

        return resultado;
    }
}