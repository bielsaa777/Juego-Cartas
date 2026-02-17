package juego;

public class AtaqueDoble extends Cartas {

    public AtaqueDoble() {
        super("Ataque Doble", 1);
    }

    @Override
    public String getDescripcion() {
        return "⚔️⚔️ Multi-Golpe: Ataca 2 veces por 3 de daño base.";
    }
    
    public void jugar(Entidad usuario, Entidad objetivo) {
        int damageBase = 3 + usuario.getFuerza();
        
        System.out.println("⚔️⚔️ ¡" + usuario.getNombre() + " realiza un ataque doble!");

        objetivo.recibirDamage(damageBase);

        if (objetivo.estaVivo()) {
            objetivo.recibirDamage(damageBase);
        }
    }
}