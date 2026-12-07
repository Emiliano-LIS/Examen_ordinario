package modelo.objetos;

import modelo.personajes.Personaje;

public class Arma extends Objeto {
    private int danoBase;

    private static final int DANO_MINIMO = 1;

    public Arma(String nombre, int peso, int danoBase){
        super(nombre, peso);
        setDanoBase(danoBase);
    }

    public void setDanoBase(int dano){
        if(dano < DANO_MINIMO){
            throw new IllegalArgumentException("El daño base del arma no puede ser menor a " + DANO_MINIMO);
        }
        this.danoBase = dano;
    }

    public int getDanoBase() {
        return danoBase;
    }

    @Override
    public void usar(Personaje personaje) {
        if(personaje.getArmaEquipada()==null){
            personaje.setArmaEquipada(this);
        }
    }
}
