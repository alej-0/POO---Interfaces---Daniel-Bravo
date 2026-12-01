import Animales.*;
import java.util.List;
import java.util.ArrayList;
import Animales.Volador;
import Tercero.*;

public class Main {
    public static void main(String[] args) {
        Animal animal=new Animal();
        Animal copiaAnimal=animal.copia();

        Perro perro= new Perro();
        Perro copiaPerro= perro.copia();

        System.out.println(animal==copiaAnimal); //false
        System.out.println(perro==copiaPerro); //false
        System.out.println(copiaPerro instanceof Perro); //true
        System.out.println(copiaPerro instanceof Animal); //true


    }
}