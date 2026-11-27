package ejercicio84;

import java.util.Vector;

public class ListaEmpleados {

    public Vector lista;
    public double totalNomina = 0;

    public ListaEmpleados() {

        lista = new Vector();
    }

    public void agregarEmpleado(Empleado empleado) {

        lista.add(empleado);
    }

    public double calcularTotalNomina() {

        totalNomina = 0;

        for (int i = 0; i < lista.size(); i++) {

            Empleado empleado =
                    (Empleado) lista.elementAt(i);

            totalNomina =
                    totalNomina + empleado.calcularNomina();
        }

        return totalNomina;
    }

    public String[][] obtenerMatriz() {

        String datos[][] =
                new String[lista.size()][3];

        for (int i = 0; i < lista.size(); i++) {

            Empleado empleado =
                    (Empleado) lista.elementAt(i);

            datos[i][0] = empleado.getNombre();

            datos[i][1] = empleado.getApellidos();

            datos[i][2] =
                    Double.toString(
                            empleado.calcularNomina()
                    );
        }

        return datos;
    }

    public String convertirTexto() {

        String texto = "";

        for (int i = 0; i < lista.size(); i++) {

            Empleado empleado =
                    (Empleado) lista.elementAt(i);

            texto = texto
                    + "Nombre = " + empleado.getNombre() + "\n"
                    + "Apellidos = " + empleado.getApellidos() + "\n"
                    + "Cargo = " + empleado.getCargo() + "\n"
                    + "Género = " + empleado.getGenero() + "\n"
                    + "Salario por día = $" + empleado.getSalarioDia() + "\n"
                    + "Días trabajados = " + empleado.getDiasTrabajados() + "\n"
                    + "Otros ingresos = $" + empleado.getOtrosIngresos() + "\n"
                    + "Pagos salud = $" + empleado.getPagosSalud() + "\n"
                    + "Aporte pensiones = $" + empleado.getAportePensiones() + "\n"
                    + "Salario mensual = $" + empleado.calcularNomina() + "\n"
                    + "-----------------------------\n";
        }

        texto = texto
                + "Total nómina = $"
                + String.format("%.2f", calcularTotalNomina());

        return texto;
    }
}