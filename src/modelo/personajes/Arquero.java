package modelo.personajes;

public class Arquero extends Jugador {
    private int punteria;
    private int flechas;

    private static final int MINIMO_FLECHAS = 0;
    private static final int FLECHAS_POR_DEFECTO = 10;
    private static final int MINIMO_PUNTERIA = 1;
    private static final int GASTO_FLECHAS = 1;

    public Arquero(String nombre, int vidaMaxima, int nivel, int limite, int punteria, int flechas){
        super(nombre, vidaMaxima, nivel, limite);
        setPunteria(punteria);
        setFlechas(flechas);

    }

    public void setPunteria(int punteria){
        if(punteria < MINIMO_PUNTERIA){
            throw new IllegalArgumentException("La punteria tiene que ser mayor a " + MINIMO_PUNTERIA);
        }
        this.punteria = punteria;
    }

    public void setFlechas(int flechas){
        if (flechas < MINIMO_FLECHAS){
            throw new IllegalArgumentException("Las flechas tienen que ser más que " + MINIMO_FLECHAS);
        }
        this.flechas = flechas;
    }

    @Override
    public void atacar(Personaje personaje) {
        System.out.println("entra");
        if (this.flechas < GASTO_FLECHAS){
            throw new IllegalCallerException("Se requieren de flechas para atacar, actualmente cuenta con " + this.flechas);
        }
        System.out.println("efectua " + calcularAtaque());
        personaje.recibirDano(calcularAtaque());
        this.flechas-=GASTO_FLECHAS;
    }

    @Override
    public int calcularAtaque() {
        return punteria+nivel;
    }

    @Override
    public void eliminarPersonaje() {
        if(getVidaActual() == 0){
            // WIP
        }
    }
}
