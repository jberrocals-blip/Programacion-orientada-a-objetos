package ejercicio3;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CalculosNumericos {

    public static double calcularLogaritmoNeperiano(double valor) {

        try {

            if (valor < 0) {

                throw new ArithmeticException(
                        "El valor debe ser un número positivo"
                );
            }

            double resultado = Math.log(valor);

            return resultado;

        } catch (ArithmeticException e) {

            throw new ArithmeticException(
                    "El valor debe ser un número positivo para calcular el logaritmo"
            );

        } catch (InputMismatchException e) {

            throw new InputMismatchException(
                    "El valor debe ser numérico para calcular el logaritmo"
            );
        }
    }

    public static double calcularRaizCuadrada(double valor) {

        try {

            if (valor < 0) {

                throw new ArithmeticException(
                        "El valor debe ser un número positivo"
                );
            }

            double resultado = Math.sqrt(valor);

            return resultado;

        } catch (ArithmeticException e) {

            throw new ArithmeticException(
                    "El valor debe ser un número positivo para calcular la raíz cuadrada"
            );

        } catch (InputMismatchException e) {

            throw new InputMismatchException(
                    "El valor debe ser numérico para calcular la raíz cuadrada"
            );
        }
    }

    public static double convertirValor(String texto) {

        Scanner teclado = new Scanner(texto);

        try {

            return teclado.nextDouble();

        } catch (InputMismatchException e) {

            throw new InputMismatchException(
                    "El valor debe ser numérico."
            );
        }
    }
}