package Animales;

import java.util.ArrayList;

public abstract class Animal {
    public String nombre;
    ArrayList<Animal> animales = new ArrayList<>();

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
    public abstract void emitirSonido();

    public abstract Animal copia();
    /*
    public Animal copia() {
        return new Animal();
    }
    Animal a =new Perro();
    Animal copia = a.duplicar();
    Perro p = new Perro().duplicar();*/
}
