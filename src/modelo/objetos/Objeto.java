package modelo.objetos;

import modelo.personajes.Personaje;

public abstract class Objeto {
    private int peso;
    private String nombre;

    private static final int PESO_MINIMO = 1;

    public Objeto(String nombre, int peso){
        setNombre(nombre);
        setPeso(peso);
    }

    public void setNombre(String nombre){
        if (nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombre = nombre;
    }

    public void setPeso(int peso){
        if(peso < PESO_MINIMO){
            throw new IllegalArgumentException("El peso tiene que ser mayor a " + PESO_MINIMO);
        }
        this.peso = peso;
    }

    public int getPeso(){
        return this.peso;
    }

    public String getNombre(){
        return this.nombre;
    }

    public abstract void usar(Personaje personaje);
}
