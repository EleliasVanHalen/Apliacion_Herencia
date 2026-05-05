package models;

public class EmpleadoPorHoras extends Empleado{
    private int horasdetrabajo;
    private double pagoporhora;

    public EmpleadoPorHoras(String nombre, int horasdetrabajo, double pagoporhora) {
        super(nombre, 0);
        this.horasdetrabajo = horasdetrabajo;
        this.pagoporhora = pagoporhora;
    }

    @Override
    public double CalcularSalario() {
        return horasdetrabajo * pagoporhora ;
    }
}
