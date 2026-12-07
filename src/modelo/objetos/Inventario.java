package modelo.objetos;

import java.util.List;
import java.util.ArrayList;

public class Inventario {
    private int capacidad;
    private int pesoActual;
    private final List<Objeto> InventarioObjetos;

    private static final int CAPACIDAD_MINIMA = 1;
    private static final int PESO_POR_DEFECTO = 0;

    public Inventario (int limite){
        setLimite(limite);
        this.pesoActual = PESO_POR_DEFECTO;
        InventarioObjetos = new ArrayList<>();
    }

    public void setLimite(int limite){
        if (limite < CAPACIDAD_MINIMA) {
            throw new IllegalArgumentException("El la capacidad del inventario debe de ser mayor a " + CAPACIDAD_MINIMA);
        }
        this.capacidad = limite;
    }

    public void addObjeto(Objeto objeto){
        if (objeto == null){
            throw new IllegalArgumentException("El objeto no puede ser nulo");
        }

        if((pesoActual + objeto.getPeso()) > capacidad ){
            throw new IllegalArgumentException("No es posible insertar el objeto en el inventario, el pesoActual superaria la capacidad maxima");
        } else {
            InventarioObjetos.add(objeto);
            pesoActual+=objeto.getPeso();
        }
    }

    public void removeObjeto(Objeto objeto){
        if (objeto == null){
            throw new IllegalArgumentException("El objeto no puede ser nulo");
        }

        if(!estaObjeto(objeto)){
            throw new IllegalArgumentException("No puedes quitar un objeto que no está en el inventario");
        } else {
            InventarioObjetos.remove(objeto);
            pesoActual-=objeto.getPeso();
        }
    }

    public List<Objeto> listarObjetos(){
        for (Objeto o : InventarioObjetos){
            System.out.println("Se tiene en el inventario: " + o.getNombre());
        }
        return List.copyOf(InventarioObjetos);
    }

    public boolean estaObjeto(Objeto objeto){
        if(InventarioObjetos.contains(objeto)){
            return true;
        }
        return false;
    }

    public int getPesoActual(){
        return pesoActual;
    }

    public List<Objeto> vaciar() {
        List<Objeto> contenido = new ArrayList<>(InventarioObjetos);
        InventarioObjetos.clear();
        return contenido;
    }
}
