package ni.edu.uam.Vehiculos;

import ni.edu.uam.Vehiculos.modelos.Bicicleta;
import ni.edu.uam.Vehiculos.modelos.Carro;
import ni.edu.uam.Vehiculos.modelos.Moto;
import ni.edu.uam.Vehiculos.modelos.Vehiculo;

public class Main {
    public static void main(String[] args) {
        Vehiculo carro = new Carro();
        Vehiculo moto = new Moto();
        Vehiculo bicileta = new Bicicleta();

        carro.mover();
        moto.mover();
        bicileta.mover();
    }
}
