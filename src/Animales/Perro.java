package Animales;

public class Perro extends Animal{
    @Override
    public Perro copia(){
        return new Perro();
    }
}
