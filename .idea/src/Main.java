import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        boolean jugarOtra = true;


        while (jugarOtra) {

            String nombre;
            String aspecto = "";
            int tipo = 5;
            int opcion;

            // ===== INICIO=====
            do {
                System.out.print("Nombre de tu mascota: ");
                nombre = sc.nextLine();

                System.out.println("\nElige el aspecto de " + nombre + ":");
                System.out.println("1. Gato 🐱");
                System.out.println("2. Perro 🐶");
                System.out.println("3. Conejo 🐰");
                System.out.println("4. Dragón 🐲");
                System.out.print("Opción: ");
                opcion = leerNumero(sc);

                switch (opcion) {
                    case 1: aspecto = "🐱"; tipo = 1; break;
                    case 2: aspecto = "🐶"; tipo = 2; break;
                    case 3: aspecto = "🐰"; tipo = 3; break;
                    case 4: aspecto = "🐲"; tipo = 4; break;
                    default: aspecto = "👾"; tipo = 5;
                }

                System.out.println("\nTu mascota: " + nombre + " " + aspecto);
                System.out.print("¿Quieres empezar (1) o modificar algo (2)? ");
                opcion = leerNumero(sc);

            } while (opcion == 2);

            // ===== Se crea la mascota =====
            Mascota mascota = new Mascota(nombre, aspecto, tipo);
            System.out.println("¡Empezamos con " + mascota.getNombre() + " " + mascota.getAspecto() + "!");

            boolean salir = false;

            // ===== MENÚ PRINCIPAL =====
            while (!salir && mascota.estaViva()) {
                System.out.println("\n===== " + mascota.getNombre() + " " + mascota.getAspecto() + " =====");
                System.out.println("1. Dar de comer");
                System.out.println("2. Dormir");
                System.out.println("3. Jugar");
                System.out.println("4. Tienda");
                System.out.println("5. Ver estado");
                System.out.println("6. Salir");
                System.out.print("Elige una opción: ");
                opcion = leerNumero(sc);

                switch (opcion) {

                    // ----- DAR DE COMER -----
                    case 1:
                        if (mascota.getComida() == 0) {
                            System.out.println("No tienes comida. Compra en la tienda.");
                        } else {
                            System.out.println("\n¿Qué le das a " + mascota.getNombre() + "?");
                            System.out.println("1. " + mascota.getNombreComida(1) + " (hambre +3, energía -1)");
                            System.out.println("2. " + mascota.getNombreComida(2) + " (hambre +2, felicidad +1)");
                            System.out.println("3. " + mascota.getNombreComida(3) + " (hambre +1, energía +1)");
                            System.out.println("4. Volver");
                            System.out.print("Elige: ");
                            int opcionComida = leerNumero(sc);

                            if (opcionComida >= 1 && opcionComida <= 3) {
                                mascota.darDeComer(opcionComida);
                                System.out.println(mascota.getNombre() + " se ha comido: " + mascota.getNombreComida(opcionComida) + ".");
                            } else if (opcionComida != 4) {
                                System.out.println("Opción no válida.");
                            }
                        }
                        break;

                    // ----- DORMIR -----
                    case 2:
                        mascota.dormir();
                        System.out.println(mascota.getNombre() + " ha dormido. Energía +4, felicidad -1.");
                        break;

                    // ----- JUGAR -----
                    case 3:
                        System.out.println("\n===== JUGAR =====");
                        System.out.println("1. Dados 🎲");
                        System.out.println("2. Piedra, papel o tijera ✂️");
                        System.out.println("3. Pelota ⚽");
                        System.out.println("4. Tirar de la cuerda");
                        System.out.println("5. Volver");
                        System.out.print("Elige un juego: ");
                        int juego = leerNumero(sc);

                        int resultado = 0;
                        boolean hayPartida = false;

                        if (juego == 1) {
                            // Juego de los dados
                            int dadoJugador = rnd.nextInt(6) + 1;
                            int dadoMascota = rnd.nextInt(6) + 1;
                            System.out.println("Tú sacas un " + dadoJugador);
                            System.out.println(mascota.getNombre() + " saca un " + dadoMascota);

                            if (dadoJugador > dadoMascota) {
                                resultado = 1;
                            } else if (dadoJugador < dadoMascota) {
                                resultado = -1;
                            }
                            hayPartida = true;

                        } else if (juego == 2) {
                            // Piedra, papel o tijera
                            System.out.println("1. Piedra");
                            System.out.println("2. Papel");
                            System.out.println("3. Tijera");
                            System.out.print("Tu jugada: ");
                            int jugadaJugador = leerNumero(sc);

                            if (jugadaJugador >= 1 && jugadaJugador <= 3) {
                                int jugadaMascota = rnd.nextInt(3) + 1;

                                String textoJugador = "";
                                switch (jugadaJugador) {
                                    case 1: textoJugador = "Piedra"; break;
                                    case 2: textoJugador = "Papel"; break;
                                    default: textoJugador = "Tijera";
                                }
                                String textoMascota = "";
                                switch (jugadaMascota) {
                                    case 1: textoMascota = "Piedra"; break;
                                    case 2: textoMascota = "Papel"; break;
                                    default: textoMascota = "Tijera";
                                }
                                System.out.println("Tú eliges " + textoJugador);
                                System.out.println(mascota.getNombre() + " elige " + textoMascota);

                                if (jugadaJugador == jugadaMascota) {
                                    resultado = 0;
                                } else if ((jugadaJugador == 1 && jugadaMascota == 3)
                                        || (jugadaJugador == 2 && jugadaMascota == 1)
                                        || (jugadaJugador == 3 && jugadaMascota == 2)) {
                                    resultado = 1;
                                } else {
                                    resultado = -1;
                                }
                                hayPartida = true;
                            } else {
                                System.out.println("Jugada no válida.");
                            }

                        } else if (juego == 3) {
                            // Pelota: siempre divierte, pero cansa
                            mascota.jugarPelota();
                            System.out.println(mascota.getNombre() + " juega a la pelota ⚽. Felicidad +2, energía -2.");

                        } else if (juego == 4) {
                            // Tirar de la cuerda: gana quien tenga más fuerza
                            int fuerzaJugador = rnd.nextInt(10) + 1;
                            int fuerzaMascota = rnd.nextInt(10) + 1;
                            System.out.println("Tu fuerza: " + fuerzaJugador);
                            System.out.println("Fuerza de " + mascota.getNombre() + ": " + fuerzaMascota);

                            if (fuerzaJugador > fuerzaMascota) {
                                mascota.ganarCuerda();
                                System.out.println("¡Ganas! Felicidad +2, monedas +2, energía -3.");
                            } else if (fuerzaJugador < fuerzaMascota) {
                                mascota.perderCuerda();
                                System.out.println("Pierdes. Felicidad -1, energía -2.");
                            } else {
                                System.out.println("Empate. No pasa nada.");
                            }

                        } else if (juego != 5) {
                            System.out.println("Opción no válida.");
                        }

                        // Recompensas de dados y piedra, papel o tijera
                        if (hayPartida) {
                            if (resultado == 1) {
                                mascota.ganarJuego();
                                System.out.println("¡Has ganado! Felicidad +2, monedas +3, energía -2.");
                            } else if (resultado == -1) {
                                mascota.perderJuego();
                                System.out.println("Has perdido. Felicidad -1.");
                            } else {
                                System.out.println("Empate. No pasa nada.");
                            }
                        }
                        break;

                    // ----- TIENDA -----
                    case 4:
                        boolean salirTienda = false;
                        int precioComida = 2;

                        while (!salirTienda) {
                            System.out.println("\n===== TIENDA =====");
                            System.out.println("Monedas: " + mascota.getDinero());
                            System.out.println("Comida en inventario: " + mascota.getComida());
                            System.out.println("1. Comida (" + precioComida + " monedas)");
                            System.out.println("2. Salir de la tienda");
                            System.out.print("Elige una opción: ");
                            int opcionTienda = leerNumero(sc);

                            switch (opcionTienda) {
                                case 1:
                                    if (mascota.comprarComida(precioComida)) {
                                        System.out.println("Has comprado comida.");
                                    } else {
                                        System.out.println("No tienes suficientes monedas.");
                                    }
                                    break;
                                case 2:
                                    salirTienda = true;
                                    break;
                                default:
                                    System.out.println("Opción no válida.");
                            }
                        }
                        break;

                    // ----- VER ESTADO -----
                    case 5:
                        System.out.println("\n===== ESTADO DE " + mascota.getNombre() + " =====");
                        System.out.println(mascota.getAspecto());
                        System.out.println("Energía:   " + mascota.barra(mascota.getEnergia()) + " " + mascota.getEnergia() + "/10");
                        System.out.println("Hambre:    " + mascota.barra(mascota.getHambre()) + " " + mascota.getHambre() + "/10");
                        System.out.println("Felicidad: " + mascota.barra(mascota.getFelicidad()) + " " + mascota.getFelicidad() + "/10");
                        System.out.println("Monedas: " + mascota.getDinero());
                        System.out.println("Comida: " + mascota.getComida());
                        System.out.println("Estado: " + mascota.getMensajeEstado());
                        break;

                    // ----- SALIR -----
                    case 6:
                        salir = true;
                        System.out.println("¡Hasta pronto!");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }
            }

            // ===== MUERTE Y REINICIO =====
            if (!mascota.estaViva()) {
                System.out.println("\n" + mascota.getNombre() + " ha muerto de " + mascota.getCausaMuerte() + "...");
                dibujarCalavera();
                System.out.print("¿Quieres crear una nueva mascota? (1 = Sí, 2 = No): ");
                opcion = leerNumero(sc);

                if (opcion != 1) {
                    jugarOtra = false;
                }
            } else {
                jugarOtra = false;   // salió con la opción 6
            }
        }

        System.out.println("Fin del juego. ¡Gracias por jugar!");
    }

    // Lee un número; si el usuario escribe otra cosa, vuelve a preguntar
    public static int leerNumero(Scanner sc) {
        while (!sc.hasNextInt()) {
            sc.nextLine();
            System.out.print("Eso no es un número. Inténtalo de nuevo: ");
        }
        int numero = sc.nextInt();
        sc.nextLine();
        return numero;
    }

    // Dibuja una calavera con texto
    public static void dibujarCalavera() {
        System.out.println("      _______");
        System.out.println("     /       \\");
        System.out.println("    |  O   O  |");
        System.out.println("    |    ^    |");
        System.out.println("     \\  ___  /");
        System.out.println("      |_|_|_|");
        System.out.println("      GAME OVER");
    }
}