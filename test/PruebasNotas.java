import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import controll.ControladorNotas;
import modelo.RegistroDocente;
import vista.Principal;
import vista.VistaConsola;

public class PruebasNotas {

    private static void verificar(boolean cumple, String mensaje) {
        if (!cumple) {
            throw new AssertionError(mensaje);
        }
    }

    private static void probarLimites(ControladorNotas controlador) {
        double[] puntos = {0, 64.99, 65, 69.99, 70, 100};
        int[] esperados = {3, 3, 2, 2, 1, 1};
        for (int i = 0; i < puntos.length; i++) {
            verificar(controlador.estado(puntos[i]) == esperados[i], "Puntaje " + puntos[i]);
        }

        double[] invalidos = {-1, 101, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY};
        for (double dato : invalidos) {
            try {
                controlador.estado(dato);
                throw new AssertionError("Se aceptó el valor " + dato);
            } catch (IllegalArgumentException esperado) {
                // Un dato fuera de escala no puede recibir un estado académico.
            }
        }
    }

    private static void probarCurso(ControladorNotas controlador, int id) {
        RegistroDocente registro = new RegistroDocente(id);
        controlador.registrarYCalcular(registro);
        double[][] matriz = registro.getMatrizNotas();
        verificar(matriz.length == 30, "Cantidad de estudiantes");
        int[] conteo = new int[4];
        int sumaCurso = 0;
        for (double[] fila : matriz) {
            verificar(fila.length == 12, "Columnas de la matriz");
            int puntos = 0;
            for (int n = 0; n < 10; n++) {
                int centesimas = (int) Math.round(fila[n] * 100);
                verificar(centesimas >= 0 && centesimas < 1000, "Rango de nota");
                verificar(fila[n] == centesimas / 100.0, "Precisión de nota");
                puntos += centesimas;
            }
            verificar(fila[10] == puntos / 100.0, "Suma por estudiante");
            int codigo = puntos < 6500 ? 3 : puntos < 7000 ? 2 : 1;
            verificar(fila[11] == codigo, "Clasificación por puntaje");
            conteo[codigo]++;
            sumaCurso += puntos;
        }
        verificar(registro.getPromedioTotal() == sumaCurso / 3000.0, "Media del curso");
        verificar(registro.getPorcentajeAprobados() == conteo[1] * 100.0 / 30, "Aprobados");
        verificar(registro.getPorcentajeSuspensos() == conteo[2] * 100.0 / 30, "Suspensos");
        verificar(registro.getPorcentajeReprobados() == conteo[3] * 100.0 / 30, "Reprobados");
    }

    private static void probarImpresion(ControladorNotas controlador) {
        RegistroDocente registro = new RegistroDocente(1);
        double[][] matriz = registro.getMatrizNotas();
        for (int i = 0; i < matriz.length; i++) {
            // Siete notas de 6, dos de 9 y una última nota de 4.99 o 9.99.
            for (int n = 0; n < 7; n++) {
                matriz[i][n] = 6;
            }
            matriz[i][7] = 9;
            matriz[i][8] = 9;
            matriz[i][9] = i % 2 == 0 ? 4.99 : 9.99;
            matriz[i][10] = i % 2 == 0 ? 64.99 : 69.99;
            matriz[i][11] = controlador.estado(matriz[i][10]);
        }
        registro.setPromedioTotal(67.49);
        registro.setPorcentajeSuspensos(50);
        registro.setPorcentajeReprobados(50);

        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream captura = new PrintStream(salida, true, StandardCharsets.UTF_8)) {
            System.setOut(captura);
            new VistaConsola().imprimirTablaDocente(registro);
        } finally {
            System.setOut(original);
        }
        String texto = salida.toString(StandardCharsets.UTF_8).replaceAll("\\s+", " ");
        verificar(texto.contains("64.99 REPROBADO"), "Límite de suspenso");
        verificar(texto.contains("69.99 SUSPENSO"), "Límite de aprobación");
    }

    private static void probarHilos() throws InterruptedException {
        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream captura = new PrintStream(salida, true, StandardCharsets.UTF_8)) {
            System.setOut(captura);
            Principal.main(new String[0]);
        } finally {
            System.setOut(original);
        }
        String[] lineas = salida.toString(StandardCharsets.UTF_8).split("\\R");
        boolean[] visto = new boolean[4];
        int pos = 0;
        for (int i = 0; i < 3; i++) {
            verificar(lineas[pos].matches("DOCENTE [123]"), "Inicio de tabla");
            int id = Integer.parseInt(lineas[pos++].split(" ")[1]);
            verificar(!visto[id], "Docente duplicado");
            visto[id] = true;
            verificar(lineas[pos++].startsWith("ESTUDIANTE"), "Encabezado");
            for (int est = 1; est <= 30; est++) {
                String[] fila = lineas[pos++].split("\\s+");
                verificar(fila.length == 13 && fila[0].equals("estudiante" + est), "Fila mezclada");
            }
            verificar(lineas[pos++].isBlank(), "Separación del resumen");
            verificar(lineas[pos++].startsWith("Promedio total"), "Media");
            verificar(lineas[pos++].startsWith("% de Aprobados"), "Porcentaje de aprobados");
            verificar(lineas[pos++].startsWith("% de Suspensos"), "Porcentaje de suspensos");
            verificar(lineas[pos++].startsWith("% de Reprobados"), "Porcentaje de reprobados");
            verificar(lineas[pos++].startsWith("***"), "Fin de tabla");
        }
        verificar(pos == lineas.length - 1 && lineas[pos].endsWith("procesados: 3"), "Fin de hilos");
    }

    public static void main(String[] args) throws InterruptedException {
        ControladorNotas controlador = new ControladorNotas();
        probarLimites(controlador);
        probarImpresion(controlador);
        for (int id = 1; id <= 100; id++) {
            probarCurso(controlador, id);
        }
        for (int i = 0; i < 20; i++) {
            probarHilos();
        }
        System.out.println("Pruebas correctas: límites, impresión, 100 cursos y 20 ejecuciones con 3 hilos.");
    }
}
