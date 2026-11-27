package ejercicio5;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;

public class LeerArchivo {

    public String leer(String nombreArchivo) {

        String resultado = "";

        try {

            FileInputStream archivo =
                    new FileInputStream(nombreArchivo);

            InputStreamReader conversor =
                    new InputStreamReader(archivo);

            BufferedReader filtro =
                    new BufferedReader(conversor);

            String linea = filtro.readLine();

            while (linea != null) {

                resultado += linea + "\n";

                linea = filtro.readLine();
            }

            filtro.close();

        } catch (Exception e) {

            resultado = "No se pudo leer el archivo.";
        }

        return resultado;
    }
}