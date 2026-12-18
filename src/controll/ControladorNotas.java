package controll;

import modelo.RegistroDocente;

public class ControladorNotas {

    public void registrarYCalcular(RegistroDocente registro) {
        double[][] matriz = registro.getMatrizNotas();
        double sumaPromediosCurso = 0;
        int aprobados = 0;
        int suspensos = 0;
        int reprobados = 0;

        for (int est = 0; est < RegistroDocente.NUM_ESTUDIANTES; est++) {
            double sumaNotasEstudiante = 0; 

            for (int n = 0; n < RegistroDocente.NUM_NOTAS; n++) {
                double nota = Math.random() * 10;


                matriz[est][n] = nota;
                sumaNotasEstudiante += nota;
            }

            double promedio = sumaNotasEstudiante;
            matriz[est][RegistroDocente.COL_PROMEDIO] = promedio;
            sumaPromediosCurso += promedio;

            int estadoEstudiante = estado(promedio);
            matriz[est][RegistroDocente.COL_ESTADO] = estadoEstudiante;

            if (estadoEstudiante == 1) {
                aprobados++;
            } else if (estadoEstudiante == 2) {
                suspensos++;
            } else {
                reprobados++;
            }
        }

        double totalEst = RegistroDocente.NUM_ESTUDIANTES;
        registro.setPromedioTotal(sumaPromediosCurso / totalEst);
        registro.setPorcentajeAprobados((aprobados * 100.0) / totalEst);
        registro.setPorcentajeSuspensos((suspensos * 100.0) / totalEst);
        registro.setPorcentajeReprobados((reprobados * 100.0) / totalEst);
    }

    public int estado(double promedio) {
        if (promedio >= 70) {
            return 1; // Aprobado
        } else if (promedio >= 65 && promedio < 70) {
            return 2; // Suspenso
        } else {
            return 3; // Reprobado
        }
    }
}