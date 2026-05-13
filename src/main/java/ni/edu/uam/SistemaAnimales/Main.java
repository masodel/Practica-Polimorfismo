package ni.edu.uam.SistemaAnimales;

import ni.edu.uam.SistemaAnimales.modelos.Animal;
import ni.edu.uam.SistemaAnimales.modelos.Gato;
import ni.edu.uam.SistemaAnimales.modelos.Perro;
import ni.edu.uam.SistemaAnimales.modelos.Vaca;

public class Main {
    public static void main(String[] args) {

        Animal[] animales = new Animal[3];

        animales[0] = new Perro();
        animales[1] = new Gato();
        animales[2] = new Vaca();

        for (Animal animal : animales){
            animal.hacerSonido();
        }
    }
}
