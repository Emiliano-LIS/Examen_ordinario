package modelo.personajes;

import java.util.List;
import java.util.ArrayList;

public class Inventario {
    private int capacidad;
    private int peso;
    private List<Objeto> InventarioObjetos;

    private static final int CAPACIDAD_MINIMA = 1;
    private static final int PESO_POR_DEFECTO = 0;

    protected Inventario (int limite){
        setLimite(limite);
        this.peso = PESO_POR_DEFECTO;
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

        if((peso + objeto.getPeso()) > capacidad ){
            throw new IllegalArgumentException("No es posible insertar el objeto en el inventario, el peso superaria la capacidad maxima");
        } else {
            InventarioObjetos.add(objeto);
            capacidad+=objeto.getPeso();
        }
    }

    public List<Objeto> listarObjetos(){
        for (Objeto o : InventarioObjetos){
            System.out.println("Se tiene en el inventario: " + o.getNombre());
        }
        return List.copyOf(InventarioObjetos);
    }

    public void removeObjeto(Objeto objeto){

    }
}
