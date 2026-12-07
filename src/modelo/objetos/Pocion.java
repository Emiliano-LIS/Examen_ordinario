package modelo.objetos;

import modelo.personajes.Personaje;

public class Pocion extends Objeto {
    private int puntosCuracion;

    private static final int CURACION_MINIMA = 1;

    public Pocion(String nombre, int peso, int puntosCuracion){
        super(nombre, peso);
        setPuntosCuracion(puntosCuracion);
    }

    public void setPuntosCuracion(int puntosCuracion){
        if(puntosCuracion < CURACION_MINIMA){
            throw new IllegalArgumentException("No es posible poner puntos de curación menor a " + CURACION_MINIMA);
        }
        this.puntosCuracion = puntosCuracion;
    }

    public int getPuntosCuracion(){
        return puntosCuracion;
    }

    @Override
    public void usar(Personaje personaje){
        if(!personaje.estaVivo()){
            throw new IllegalStateException("el personaje esta eliminado no se puede curar.");
        }

        int curar = personaje.getVidaActual() + puntosCuracion;

        personaje.quitarInventario(this);

        if(curar > personaje.getVidaMaxima()) {
            personaje.setVidaActual(personaje.getVidaMaxima());
        } else {
            personaje.setVidaActual(curar);
        }

    }
}
