package modelo;

public class Operario {

    private String cedula;
    private double sueldo;
    private int antiguedad;

    public Operario(String cedula, double sueldo, int antiguedad) {
        this.cedula = cedula;
        this.sueldo = sueldo;
        this.antiguedad = antiguedad;
    }

    public String getCedula() {
        return cedula;
    }

    public double getSueldo() {
        return sueldo;
    }

    public int getAntiguedad() {
        return antiguedad;
    }
}