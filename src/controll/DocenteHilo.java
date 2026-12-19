package controll;

import modelo.RegistroDocente;
import vista.VistaConsola;

public class DocenteHilo extends Thread {

    private final RegistroDocente registro;
    private final VistaConsola vista;

    public DocenteHilo(int idDocente, VistaConsola vista) {
        super("Docente-" + idDocente);
        this.registro = new RegistroDocente(idDocente);
        this.vista = vista;
    }

    @Override
    public void run() {
        ControladorNotas controlador = new ControladorNotas();
        controlador.registrarYCalcular(registro);
        vista.imprimirTablaDocente(registro);
    }
}
