package controll;

import java.util.concurrent.ThreadLocalRandom;

import modelo.RegistroDocente;

public class ControladorNotas {

    public void registrarYCalcular(RegistroDocente registro) {
        double[][] matriz = registro.getMatrizNotas();
        int sumaCurso = 0;
        int aprobados = 0;
        int suspensos = 0;
        int reprobados = 0;

        for (int est = 0; est < RegistroDocente.NUM_ESTUDIANTES; est++) {
            // Sumar centésimas enteras evita errores al comparar con 65 y 70.
            int sumaEstudiante = 0;
            for (int n = 0; n < RegistroDocente.NUM_NOTAS; n++) {
                int centesimas = ThreadLocalRandom.current().nextInt(1000);
                matriz[est][n] = centesimas / 100.0;
                sumaEstudiante += centesimas;
            }

            double puntaje = sumaEstudiante / 100.0;
            int codigo = estado(puntaje);
            matriz[est][RegistroDocente.COL_PROMEDIO] = puntaje;
            matriz[est][RegistroDocente.COL_ESTADO] = codigo;
            sumaCurso += sumaEstudiante;

            if (codigo == RegistroDocente.APROBADO) {
                aprobados++;
            } else if (codigo == RegistroDocente.SUSPENSO) {
                suspensos++;
            } else {
                reprobados++;
            }
        }

        int total = RegistroDocente.NUM_ESTUDIANTES;
        registro.setPromedioTotal(sumaCurso / (100.0 * total));
        registro.setPorcentajeAprobados(aprobados * 100.0 / total);
        registro.setPorcentajeSuspensos(suspensos * 100.0 / total);
        registro.setPorcentajeReprobados(reprobados * 100.0 / total);
    }

    public int estado(double promedio) {
        if (!Double.isFinite(promedio) || promedio < 0 || promedio > 100) {
            throw new IllegalArgumentException("El puntaje debe estar entre 0 y 100.");
        }
        if (promedio >= 70) {
            return RegistroDocente.APROBADO;
        }
        if (promedio >= 65) {
            return RegistroDocente.SUSPENSO;
        }
        return RegistroDocente.REPROBADO;
    }
}
