package juego;

public class DrenarVida extends Cartas {

    public DrenarVida() {
        super("Drenar Vida", 2);
    }

    @Override
    public String getDescripcion() {
        return "🩸 Vampirismo: 5 Daño + Fuerza y te curas esa cantidad.";
    }
    
    public void jugar(Entidad usuario, Entidad objetivo) {
        int damage = 5 + usuario.getFuerza();
        
        System.out.println("🩸 " + usuario.getNombre() + " roba vida al enemigo.");

        objetivo.recibirDamage(damage);

        usuario.curar(damage);
    }
}