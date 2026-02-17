package juego;

public class Curacion extends Cartas {

    public Curacion() {
        super("Poción Menor", 1);
    }
    
    @Override
    public String getDescripcion() {
        return "💚 Curación: Recuperas 8 de vida.";
    }
    
    public void jugar(Entidad usuario, Entidad objetivo) {
        System.out.println("✨ " + usuario.getNombre() + " bebe una poción.");
        usuario.recibirDamage(-8);
    }

}
