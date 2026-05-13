package ni.edu.uam.EmpleadosEmpresa.modelos;

public class EmpleadoTiempoCompleto extends Empleado{

    public EmpleadoTiempoCompleto() {
    }

    public EmpleadoTiempoCompleto(String nombre, double salario) {
        super(nombre, salario);
    }

    @Override
    public String getNombre() {
        return super.getNombre();
    }

    @Override
    public double calcularSalario() {
        return super.calcularSalario();
    }
}
