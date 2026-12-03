package modelo.personajes;

public class Guerrero extends Jugador {
    private int fuerza;

    private static final int MINIMO_FUERZA = 0;
    private static final int ADITIVO_FUERZA = 2;

    public Guerrero(String nombre, int vidaMaxima, int nivel, int limite, int fuerza){
        super(nombre, vidaMaxima, nivel, limite);
        setFuerza(fuerza);
    }

    public void setFuerza(int fuerza){
        if (fuerza < MINIMO_FUERZA){
            throw new IllegalArgumentException("La fuerza debe de ser mayor a " + MINIMO_FUERZA);
        }
        this.fuerza = fuerza;
    }

    @Override
    public void atacar(Personaje personaje) {
        System.out.println("calculo: " + calcularAtaque());
        personaje.recibirDano(calcularAtaque());
    }

    @Override
    public int calcularAtaque() {
        return (fuerza+ADITIVO_FUERZA)*nivel;
    }

    @Override
    public void eliminarPersonaje() {
        // WIP
    }

}
