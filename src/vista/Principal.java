package vista;

import controll.DocenteHilo;

public class Principal {

    private static final int DOCENTES_POR_DEFECTO = 3;
    private static final int MAX_DOCENTES = 100;

    public static void main(String[] args) throws InterruptedException {
        VistaConsola vista = new VistaConsola();
        int cantidad = DOCENTES_POR_DEFECTO;

        if (args.length > 1) {
            vista.mostrarErrorCantidad(MAX_DOCENTES);
            return;
        }
        if (args.length == 1) {
            try {
                cantidad = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                vista.mostrarErrorCantidad(MAX_DOCENTES);
                return;
            }
        }
        if (cantidad < 1 || cantidad > MAX_DOCENTES) {
            vista.mostrarErrorCantidad(MAX_DOCENTES);
            return;
        }

        DocenteHilo[] docentes = new DocenteHilo[cantidad];
        for (int i = 0; i < docentes.length; i++) {
            docentes[i] = new DocenteHilo(i + 1, vista);
            docentes[i].start();
        }

        // Esperar después de iniciar todos los hilos permite que trabajen en paralelo.
        for (DocenteHilo docente : docentes) {
            docente.join();
        }
        vista.mostrarFin(cantidad);
    }
}
