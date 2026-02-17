package juego;

public class Defensa extends Cartas {
    private int bloqueos;

    public Defensa() {
        super("Defensa", 1);
        this.bloqueos = 5;
    }

    @Override
    public String getDescripcion() {
        return "🛡️ Bloqueo: Ganas 5 de escudo.";
    }
    
    public void jugar(Entidad usuario, Entidad objetivo) {
        System.out.println("🛡️ " + usuario.getNombre() + " se defiende.");
        usuario.ganarBloqueo(5);
    }
}
