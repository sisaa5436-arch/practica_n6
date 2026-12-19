package vista;

import java.util.Locale;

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
        System.out.printf("%-10s%s%n", "PROMEDIO", "ESTADO");

        for (int est = 0; est < RegistroDocente.NUM_ESTUDIANTES; est++) {
            System.out.printf("%-13s", "estudiante" + (est + 1));
            for (int n = 0; n < RegistroDocente.NUM_NOTAS; n++) {
                System.out.printf(Locale.ROOT, "%-7.2f", matriz[est][n]);
            }

            double puntaje = matriz[est][RegistroDocente.COL_PROMEDIO];
            int codigo = (int) matriz[est][RegistroDocente.COL_ESTADO];
            System.out.printf(Locale.ROOT, "%-10.2f%s%n", puntaje, obtenerNombreEstado(codigo));
        }

        System.out.printf(Locale.ROOT, "%nPromedio total:   %.2f/100%n", registro.getPromedioTotal());
        System.out.printf(Locale.ROOT, "%% de Aprobados:   %.2f%%%n", registro.getPorcentajeAprobados());
        System.out.printf(Locale.ROOT, "%% de Suspensos:   %.2f%%%n", registro.getPorcentajeSuspensos());
        System.out.printf(Locale.ROOT, "%% de Reprobados:  %.2f%%%n", registro.getPorcentajeReprobados());
        System.out.println("*".repeat(102));
    }

    private String obtenerNombreEstado(int codigo) {
        return switch (codigo) {
            case RegistroDocente.APROBADO -> "APROBADO";
            case RegistroDocente.SUSPENSO -> "SUSPENSO";
            case RegistroDocente.REPROBADO -> "REPROBADO";
            default -> throw new IllegalArgumentException("Estado inválido: " + codigo);
        };
    }
}
