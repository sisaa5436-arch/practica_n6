package vista;

import modelo.RegistroDocente;

public class VistaConsola {

    public void mostrarErrorCantidad(int maximo) {
        System.err.println("Ingrese un único número entero de docentes entre 1 y " + maximo + ".");
    }

    public void mostrarFin(int cantidad) {
        System.out.println("Simulación finalizada. Docentes procesados: " + cantidad);
    }

    public synchronized void imprimirTablaDocente(RegistroDocente registro) {
        double[][] matriz = registro.getMatrizNotas();

        System.out.println("DOCENTE " + registro.getIdDocente());
        System.out.printf("%-13s", "ESTUDIANTE");
        for (int n = 1; n <= RegistroDocente.NUM_NOTAS; n++) {
            System.out.printf("%-7s", "NOTA" + n);
        }
        System.out.printf("%-10s%-12s%n", "PROMEDIO", "ESTADO");

        for (int est = 0; est < RegistroDocente.NUM_ESTUDIANTES; est++) {
            System.out.printf("%-13s", "estudiante" + (est + 1));

            for (int n = 0; n < RegistroDocente.NUM_NOTAS; n++) {
                System.out.printf("%-7.1f", matriz[est][n]);
            }

            double promedio = matriz[est][RegistroDocente.COL_PROMEDIO];
            int codigoEstado = (int) matriz[est][RegistroDocente.COL_ESTADO];

            System.out.printf("%-10.1f%-12s%n", promedio, obtenerNombreEstado(codigoEstado));
        }

        System.out.printf("%nPromedio total:   %.1f/100%n", registro.getPromedioTotal());
        System.out.printf("%% de Aprobados:   %.1f%%%n", registro.getPorcentajeAprobados());
        System.out.printf("%% de Suspensos:   %.1f%%%n", registro.getPorcentajeSuspensos());
        System.out.printf("%% de Reprobados:  %.1f%%%n", registro.getPorcentajeReprobados());
        System.out.println("****************************************************************************************************");
    }

    private String obtenerNombreEstado(int codigo) {
        if (codigo == 1) {
            return "APROBADO";
        } else if (codigo == 2) {
            return "SUSPENSO";
        } else {
            return "REPROBADO";
        }
    }
}
