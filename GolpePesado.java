package juego;

public class GolpePesado extends Cartas {

    public GolpePesado() {
        super("Golpe Pesado", 2);
    }

    @Override
    public String getDescripcion() {
        return "🔨 Ataque Fuerte: Hace 12 de daño (+ Fuerza).";
    }
    
    public void jugar(Entidad usuario, Entidad objetivo) {
        int damageTotal = 12 + usuario.getFuerza();      
        System.out.println("🔨 " + usuario.getNombre() + " machaca (" + damageTotal + " daño).");
        objetivo.recibirDamage(damageTotal);
    }
}