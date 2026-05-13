package ni.edu.uam.EmpleadosEmpresa.modelos;

public class EmpleadoPorHoras extends Empleado{

    private double horasTrabajadas;
    private double pagoPorHora;

    public EmpleadoPorHoras() {
    }

    public EmpleadoPorHoras(String nombre, double horasTrabajadas, double pagoPorHora) {
        super(nombre);
        this.horasTrabajadas = horasTrabajadas;
        this.pagoPorHora = pagoPorHora;
    }

    @Override
    public String getNombre(){
        return super.getNombre();
    }

    @Override
    public double calcularSalario() {
        return horasTrabajadas * pagoPorHora;
    }
}
