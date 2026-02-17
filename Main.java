package juego;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorPersistencia gestor = new GestorPersistencia();

        Jugador heroe = null;
        Enemigo enemigoActual = null;
        int nivel = 1;
        boolean salirJuego = false;
        
        System.out.println("=== BIENVENIDO A LA MAZMORRA ===");
        System.out.println("1. Nueva Partida");
        System.out.println("2. Cargar Partida");
        System.out.print("> ");
        int opcionMenu = sc.nextInt();
        
        if (opcionMenu == 2) {
            DatosPartida datos = gestor.cargarPartida();
            if (datos != null) {
                heroe = datos.jugador;
                enemigoActual = datos.enemigo;
                nivel = datos.nivel;
                System.out.println("✅ Partida cargada. Nivel: " + nivel);
                if (enemigoActual == null || !enemigoActual.estaVivo()) {
                    System.out.println("Generando nuevo enemigo para el nivel " + nivel + "...");
                    String nombreEnemigo = "Enemigo Nivel " + nivel;
                    int vidaEnemigo = 20 + (nivel * 5);
                    enemigoActual = new Enemigo(nombreEnemigo, vidaEnemigo);
                    enemigoActual.intencion();
                }
            } else {
                System.out.println("No existe partida guardada. Se creará una nueva.");
                opcionMenu = 1;
            }
        }

        if (opcionMenu == 1) {
            System.out.println("Introduce tu nombre:");
            String nombre = sc.next();
            heroe = new Jugador(nombre, 50);
            
            heroe.agregarCartaAlMazo(new Golpe());
            heroe.agregarCartaAlMazo(new Golpe());
            heroe.agregarCartaAlMazo(new Golpe());
            heroe.agregarCartaAlMazo(new Golpe());
            heroe.agregarCartaAlMazo(new Defensa());
            heroe.agregarCartaAlMazo(new Defensa());
            heroe.agregarCartaAlMazo(new Defensa());
            heroe.barajar();
            
            nivel = 1;
            enemigoActual = new Enemigo("Slime Nivel 1", 25);
            enemigoActual.intencion();
        }

        while (heroe.estaVivo() && !salirJuego) {

            if (!enemigoActual.estaVivo()) {
                nivel++;
                System.out.println("\n🎁 --- ELIGE TU RECOMPENSA ---");

                ArrayList<Cartas> opcionesRecompensa = new ArrayList<>();
                for (int i = 0; i < 3; i++) {
                    opcionesRecompensa.add(generarCartaAleatoria());
                }

                for (int i = 0; i < opcionesRecompensa.size(); i++) {
                    Cartas c = opcionesRecompensa.get(i);
                    System.out.println((i + 1) + ". [" + c.getNombre() + "] (" + c.getCoste() + "⚡) " + c.getDescripcion());
                }
                System.out.println("4. [Pasar] No quiero ninguna.");

                System.out.print("> Elige (1-3): ");
                int eleccion = sc.nextInt();

                if (eleccion >= 1 && eleccion <= 3) {
                    Cartas cartaElegida = opcionesRecompensa.get(eleccion - 1);
                    heroe.agregarCartaAlMazo(cartaElegida);
                    System.out.println("✨ ¡Has añadido " + cartaElegida.getNombre() + " a tu mazo!");
                } else {
                    System.out.println("Decides continuar sin coger nada.");
                }

                System.out.println("Guardando progreso...");
                gestor.guardarPartida(new DatosPartida(heroe, enemigoActual, nivel));
                
                System.out.println("\nPresiona una tecla y enter para el siguiente nivel...");
                sc.next();
                
                String nombreEnemigo = "Enemigo Nivel " + nivel;
                int vidaEnemigo = 20 + (nivel * 5);
                enemigoActual = new Enemigo(nombreEnemigo, vidaEnemigo);
                enemigoActual.intencion();
                
                System.out.println("\n*** AVANZAS AL NIVEL " + nivel + " ***");
                heroe.descartarMano();
                heroe.barajar();
            }

            while (heroe.estaVivo() && enemigoActual.estaVivo() && !salirJuego) {

                limpiarPantalla(); 
                System.out.println("------------------------------------------------");
                System.out.println(Colores.ROJO + " NIVEL " + nivel + " VS " + enemigoActual.getNombre() + Colores.RESET);
                System.out.println("------------------------------------------------");

                enemigoActual.dibujar();

                heroe.rellenarEnergia();

             if (heroe.getMano().isEmpty()) { 
                 System.out.println("🎴 Robando mano inicial (5 cartas)...");
                 
                 for (int i = 0; i < 5; i++) {
                     heroe.robar();
                 }
             }

                boolean turnoTerminado = false;

                while (!turnoTerminado && enemigoActual.estaVivo() && !salirJuego) {
                    System.out.println("\nEnemigo: " + enemigoActual.getEstado());
                    System.out.println("Intención: " + enemigoActual.getIntencion());
                    System.out.println("Tú: " + heroe.getEstado() + " | " + heroe.getInfoEnergia());
                    System.out.println(Colores.CYAN + "\n--- TU MANO ---" + Colores.RESET);
                    ArrayList<Cartas> mano = heroe.getMano();
                    
                    for (int i = 0; i < mano.size(); i++) {
                        Cartas c = mano.get(i);
                        System.out.println("[" + (i + 1) + "] " + 
                                           Colores.AMARILLO + c.getNombre() + Colores.RESET + 
                                           " (" + c.getCoste() + "⚡) " + 
                                           Colores.VERDE + ">> " + c.getDescripcion() + Colores.RESET);
                    }

                    System.out.println("\n-----------------------------");
                    System.out.println("[1-" + mano.size() + "] Jugar Carta");
                    System.out.println("[8] 🔍 Inspeccionar Carta");
                    System.out.println("[0] ⏭️ Terminar Turno");
                    System.out.println("[9] 💾 Guardar y Salir");
                    System.out.print("> Elige: ");

                    int entrada = sc.nextInt();
                    
                    if (entrada == 9) {
                        System.out.println("Guardando estado del juego...");
                        DatosPartida datosAGuardar = new DatosPartida(heroe, enemigoActual, nivel);
                        gestor.guardarPartida(datosAGuardar);
                        salirJuego = true;
                        turnoTerminado = true;
                        
                    } else if (entrada == 0) {
                        System.out.println("⏳ Pasas tu turno.");
                        turnoTerminado = true;

                    } else if (entrada == 8) {
                        System.out.print("¿Qué número de carta quieres leer? ");
                        int indexCarta = sc.nextInt() - 1;
                        
                        if (indexCarta >= 0 && indexCarta < mano.size()) {
                            Cartas c = mano.get(indexCarta);
                            System.out.println("\n------------------------------");
                            System.out.println(Colores.AMARILLO + c.getNombre().toUpperCase() + Colores.RESET);
                            System.out.println("Coste: " + c.getCoste());
                            System.out.println("Efecto: " + c.getDescripcion());
                            System.out.println("------------------------------\n");
                            try { Thread.sleep(2000); } catch(Exception e) {}
                        } else {
                            System.out.println("❌ Carta no válida.");
                        }

                    } else if (entrada >= 1 && entrada <= mano.size()) {
                         boolean jugada = heroe.jugarCarta(entrada - 1, enemigoActual);
                         if(!jugada) {
                             System.out.println("❌ No tienes suficiente energía.");
                         } else {
                             try { Thread.sleep(800); } catch(Exception e) {}
                         }
                    } else {
                        System.out.println("⚠️ Opción no válida.");
                    }
                }

                if (!salirJuego) {
                    heroe.descartarMano();
                    
                    if (enemigoActual.estaVivo()) {
                        System.out.println("\n" + Colores.ROJO + "--- TURNO ENEMIGO ---" + Colores.RESET);

                        try { Thread.sleep(1000); } catch(Exception e) {}
                        
                        int dmg = enemigoActual.accionEnemigo();                
                        if (dmg > 0) {
                            System.out.println("¡" + enemigoActual.getNombre() + " ataca con fuerza!");
                            heroe.recibirDamage(dmg);
                        } else {
                            System.out.println("El enemigo duda y no ataca.");
                        }
                        enemigoActual.intencion();

                        try { Thread.sleep(1500); } catch(Exception e) {}
                    }
                }
            }
        }
        
        System.out.println("Programa finalizado.");
        sc.close();
    }

    public static Cartas generarCartaAleatoria() {
        int indice = (int) (Math.random() * 6); 
        switch (indice) {
            case 0: return new GolpePesado();
            case 1: return new Curacion();
            case 2: return new PocionFuerza();
            case 3: return new AtaqueDoble();
            case 4: return new DrenarVida();
            case 5: return new Defensa();
            default: return new Golpe();
        }
    }

    public static void limpiarPantalla() {
        for (int i = 0; i < 30; i++) {
            System.out.println();
        }
    }
}