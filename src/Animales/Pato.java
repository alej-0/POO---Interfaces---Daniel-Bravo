package Animales;

import Tercero.Caminante;

public class Pato extends Animal
    implements Nadador, Volador, Caminante
{
    public Pato(String nombre){
        super(nombre);
    }
    @Override
    public void emitirSonido(){
        System.out.println("Cuac");
    }
    @Override
    public void volar(){
        System.out.println("Vuelo");
    }
    @Override
    public void nadar(){
        System.out.println("Nado");
    }
    @Override
    public void caminar(){
        System.out.println("Camino");
    }
}
