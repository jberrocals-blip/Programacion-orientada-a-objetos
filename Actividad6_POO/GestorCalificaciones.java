package actividad6;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class GestorCalificaciones {

    private final Path archivo = Path.of("Calificaciones.txt");

    // CREATE: crear una nueva calificación
    public Calificacion crearCalificacion(
            String nombre, String materia, double nota)
            throws IOException {

        validarDatos(nombre, materia, nota);

        List<Calificacion> lista = leerCalificaciones();

        int nuevoId = obtenerSiguienteId(lista);

        Calificacion nueva = new Calificacion(
                nuevoId,
                nombre.trim(),
                materia.trim(),
                nota
        );

        lista.add(nueva);

        guardarCalificaciones(lista);

        return nueva;
    }

    // READ: leer todas las calificaciones
    public List<Calificacion> leerCalificaciones()
            throws IOException {

        List<Calificacion> lista = new ArrayList<>();

        if (!Files.exists(archivo)) {
            return lista;
        }

        List<String> lineas = Files.readAllLines(
                archivo, StandardCharsets.UTF_8
        );

        int numeroLinea = 0;

        for (String linea : lineas) {

            numeroLinea++;

            if (linea.trim().isEmpty()) {
                continue;
            }

            String[] datos = linea.split("\\|", -1);

            if (datos.length != 4) {
                throw new IOException(
                        "Registro inválido en la línea "
                        + numeroLinea
                );
            }

            try {

                int id = Integer.parseInt(datos[0]);
                String nombre = datos[1];
                String materia = datos[2];
                double nota = Double.parseDouble(datos[3]);

                Calificacion calificacion = new Calificacion(
                        id, nombre, materia, nota
                );

                lista.add(calificacion);

            } catch (NumberFormatException e) {

                throw new IOException(
                        "Datos incorrectos en la línea "
                        + numeroLinea, e
                );
            }
        }

        return lista;
    }

    // UPDATE: actualizar una calificación existente
    public boolean actualizarCalificacion(
            int id, String nombre, String materia, double nota)
            throws IOException {

        validarDatos(nombre, materia, nota);

        List<Calificacion> lista = leerCalificaciones();

        for (Calificacion calificacion : lista) {

            if (calificacion.getId() == id) {

                calificacion.setNombreEstudiante(nombre.trim());
                calificacion.setMateria(materia.trim());
                calificacion.setCalificacion(nota);

                guardarCalificaciones(lista);

                return true;
            }
        }

        return false;
    }

    // DELETE: eliminar una calificación
    public boolean eliminarCalificacion(int id)
            throws IOException {

        List<Calificacion> lista = leerCalificaciones();

        boolean eliminado = false;

        for (int i = 0; i < lista.size(); i++) {

            if (lista.get(i).getId() == id) {

                lista.remove(i);
                eliminado = true;
                break;
            }
        }

        if (eliminado) {
            guardarCalificaciones(lista);
        }

        return eliminado;
    }

    // Guardar todos los registros en el archivo
    private void guardarCalificaciones(
            List<Calificacion> lista) throws IOException {

        try (BufferedWriter escritor = Files.newBufferedWriter(
                archivo, StandardCharsets.UTF_8)) {

            for (Calificacion calificacion : lista) {

                escritor.write(
                        calificacion.getId() + "|"
                        + calificacion.getNombreEstudiante() + "|"
                        + calificacion.getMateria() + "|"
                        + calificacion.getCalificacion()
                );

                escritor.newLine();
            }
        }
    }

    // Generar identificador automático
    private int obtenerSiguienteId(List<Calificacion> lista) {

        int mayorId = 0;

        for (Calificacion calificacion : lista) {

            if (calificacion.getId() > mayorId) {
                mayorId = calificacion.getId();
            }
        }

        return mayorId + 1;
    }

    // Validar los datos ingresados
    private void validarDatos(
            String nombre, String materia, double nota) {

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe ingresar el nombre del estudiante."
            );
        }

        if (materia == null || materia.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe ingresar la materia."
            );
        }

        if (nombre.contains("|") || materia.contains("|")
                || nombre.contains("\n") || materia.contains("\n")
                || nombre.contains("\r") || materia.contains("\r")) {

            throw new IllegalArgumentException(
                    "El nombre y la materia contienen caracteres no permitidos."
            );
        }

        if (!Double.isFinite(nota) || nota < 0 || nota > 5) {
            throw new IllegalArgumentException(
                    "La calificación debe estar entre 0.0 y 5.0."
            );
        }
    }
}