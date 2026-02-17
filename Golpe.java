package juego;

public class Golpe extends Cartas {
    private int daño;

    public Golpe() {
        super("Golpe", 1);
        this.daño = 6;
    }

    @Override
    public String getDescripcion() {
        return "⚔️ Ataque: Hace 6 de daño (+ Fuerza).";
    }
    public void jugar(Entidad usuario, Entidad objetivo) {
        int damageTotal = 6 + usuario.getFuerza();       
        System.out.println("⚔️ " + usuario.getNombre() + " golpea con fuerza (" + damageTotal + " daño).");
        objetivo.recibirDamage(damageTotal);
    }
}