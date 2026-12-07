package modelo.personajes;

import modelo.mundo.Equipo;
import modelo.objetos.Arma;
import modelo.objetos.Inventario;
import modelo.objetos.Objeto;

import java.util.List;

public abstract class Personaje extends Combatiente {
    private Inventario inventario;
    private Arma armaEquipada;
    private Equipo equipo;

    Personaje(String nombre, int vidaMaxima, int nivel, int limite){
        super(nombre, vidaMaxima, nivel);
        this.inventario = new Inventario(limite);
    }

    public void setArmaEquipada(Arma arma){
        if(arma == null){
            throw new IllegalArgumentException("El arma no puede ser nula");
        }
        if(inventario.estaObjeto(arma)){
            this.armaEquipada = arma;
        } else {
            throw new IllegalArgumentException("El arma debe de estar en el inventario de " + this.getNombre());
        }
    }

    public void desequiparArma(){
        if(this.armaEquipada==null) return;
        this.armaEquipada=null;
    }

    public void agregarInventario(Objeto objeto) {
        if(objeto == null){
            throw new IllegalArgumentException("El objeto no puede ser nulo");
        }
        inventario.addObjeto(objeto);
    }

    public void quitarInventario(Objeto objeto) {
        if(objeto == null){
            throw new IllegalArgumentException("El objeto no puede ser nulo");
        }
        if(objeto == armaEquipada) {
            desequiparArma();
        }
        inventario.removeObjeto(objeto);
    }

    public List<Objeto> soltarObjetos() {
        List<Objeto> objetos = inventario.vaciar();
        armaEquipada = null;
        this.inventario = null;
        return objetos;
    }

    public Arma getArmaEquipada() {
        return armaEquipada;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    public boolean tieneEquipo() {
        return equipo != null;
    }

    public abstract int atacar(Combatiente combatiente, int bonus);
    public abstract int calcularAtaque();
}
