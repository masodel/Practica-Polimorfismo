package ni.edu.uam.EmpleadosEmpresa;

import ni.edu.uam.EmpleadosEmpresa.modelos.Empleado;
import ni.edu.uam.EmpleadosEmpresa.modelos.EmpleadoPorHoras;
import ni.edu.uam.EmpleadosEmpresa.modelos.EmpleadoTiempoCompleto;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Empleado> empleados = new ArrayList<>();

        empleados.add(new EmpleadoPorHoras("Juan", 8, 15));
        empleados.add(new EmpleadoTiempoCompleto("Ana", 1200));
        empleados.add(new EmpleadoPorHoras("Carlos", 4, 12));
        empleados.add(new EmpleadoTiempoCompleto("El Gran y Todo Poderoso Rolando Gamer CRACK", 300000000));

        for (Empleado empleado : empleados) {
            System.out.println("El salario de " + empleado.getNombre() + " empleado es: " + empleado.calcularSalario());
        }
    }
}
