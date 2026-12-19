package modelo;

public class RegistroDocente {

    public static final int NUM_ESTUDIANTES = 30;
    public static final int NUM_NOTAS = 10;
    public static final int COL_PROMEDIO = 10;
    public static final int COL_ESTADO = 11;
    public static final int NUM_COLUMNAS = 12;

    public static final int APROBADO = 1;
    public static final int SUSPENSO = 2;
    public static final int REPROBADO = 3;

    private int idDocente;
    private double[][] matrizNotas; // [30][12]
    private double promedioTotal;
    private double porcentajeAprobados;
    private double porcentajeSuspensos;
    private double porcentajeReprobados;

    public RegistroDocente(int idDocente) {
        this.idDocente = idDocente;
        this.matrizNotas = new double[NUM_ESTUDIANTES][NUM_COLUMNAS];
    }

    public int getIdDocente() {
        return idDocente;
    }

    public void setIdDocente(int idDocente) {
        this.idDocente = idDocente;
    }

    public double[][] getMatrizNotas() {
        return matrizNotas;
    }

    public void setMatrizNotas(double[][] matrizNotas) {
        this.matrizNotas = matrizNotas;
    }

    public double getPromedioTotal() {
        return promedioTotal;
    }

    public void setPromedioTotal(double promedioTotal) {
        this.promedioTotal = promedioTotal;
    }

    public double getPorcentajeAprobados() {
        return porcentajeAprobados;
    }

    public void setPorcentajeAprobados(double porcentajeAprobados) {
        this.porcentajeAprobados = porcentajeAprobados;
    }

    public double getPorcentajeSuspensos() {
        return porcentajeSuspensos;
    }

    public void setPorcentajeSuspensos(double porcentajeSuspensos) {
        this.porcentajeSuspensos = porcentajeSuspensos;
    }

    public double getPorcentajeReprobados() {
        return porcentajeReprobados;
    }

    public void setPorcentajeReprobados(double porcentajeReprobados) {
        this.porcentajeReprobados = porcentajeReprobados;
    }
}
