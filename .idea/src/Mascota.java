public class Mascota {

    // ===== Atributos =====
    private String nombre;
    private String aspecto;
    private int tipo;        // 1 = gato, 2 = perro, 3 = conejo, 4 = dragón, 5 = otro
    private int energia;
    private int hambre;
    private int felicidad;
    private int dinero;
    private int comida;

    // ===== Constructor =====
    public Mascota(String nombre, String aspecto, int tipo) {
        this.nombre = nombre;
        this.aspecto = aspecto;
        this.tipo = tipo;
        this.energia = 5;
        this.hambre = 5;
        this.felicidad = 5;
        this.dinero = 5;
        this.comida = 0;
    }

    // ===== Getters =====
    public String getNombre() { return nombre; }
    public String getAspecto() { return aspecto; }
    public int getTipo() { return tipo; }
    public int getEnergia() { return energia; }
    public int getHambre() { return hambre; }
    public int getFelicidad() { return felicidad; }
    public int getDinero() { return dinero; }
    public int getComida() { return comida; }

    // Mantiene un valor entre 0 y 10
    private int limitar(int valor) {
        if (valor > 10) {
            valor = 10;
        }
        if (valor < 0) {
            valor = 0;
        }
        return valor;
    }

    // ===== Comida según el animal =====
    public String getNombreComida(int opcionComida) {
        String texto = "";

        if (tipo == 1) {            // gato
            if (opcionComida == 1) {
                texto = "Pescado";
            } else if (opcionComida == 2) {
                texto = "Croquetas";
            } else {
                texto = "Leche";
            }
        } else if (tipo == 2) {     // perro
            if (opcionComida == 1) {
                texto = "Pienso";
            } else if (opcionComida == 2) {
                texto = "Hueso";
            } else {
                texto = "Salchicha";
            }
        } else if (tipo == 3) {     // conejo
            if (opcionComida == 1) {
                texto = "Zanahoria";
            } else if (opcionComida == 2) {
                texto = "Lechuga";
            } else {
                texto = "Heno";
            }
        } else if (tipo == 4) {     // dragón
            if (opcionComida == 1) {
                texto = "Carne";
            } else if (opcionComida == 2) {
                texto = "Roca de lava";
            } else {
                texto = "Gema brillante";
            }
        } else {                    // otro
            if (opcionComida == 1) {
                texto = "Batería";
            } else if (opcionComida == 2) {
                texto = "Chip";
            } else {
                texto = "Píxel";
            }
        }

        return texto;
    }

    // ===== Acciones =====

    // Dar de comer
    public boolean darDeComer(int opcionComida) {
        if (comida > 0) {
            comida--;
            if (opcionComida == 1) {
                hambre = limitar(hambre + 3);
                energia = limitar(energia - 1);
            } else if (opcionComida == 2) {
                hambre = limitar(hambre + 2);
                felicidad = limitar(felicidad + 1);
            } else {
                hambre = limitar(hambre + 1);
                energia = limitar(energia + 1);
            }
            return true;
        }
        return false;
    }

    // Dormir: energía +4, felicidad -1
    public void dormir() {
        energia = limitar(energia + 4);
        felicidad = limitar(felicidad - 1);
        hambre = limitar(hambre - 1);   // EXTRA: dormir da hambre
    }

    // Comprar comida
    public boolean comprarComida(int precio) {
        if (dinero >= precio) {
            dinero = dinero - precio;
            comida++;
            return true;
        }
        return false;
    }

    // Ganar dados o piedra, papel o tijera: felicidad +2, monedas +3, energía -2
    public void ganarJuego() {
        felicidad = limitar(felicidad + 2);
        dinero = dinero + 3;
        energia = limitar(energia - 2);
        hambre = limitar(hambre - 1);   // EXTRA
    }

    // Perder dados o piedra, papel o tijera: felicidad -1
    public void perderJuego() {
        felicidad = limitar(felicidad - 1);
        hambre = limitar(hambre - 1);   // EXTRA
    }

    // Jugar a la pelota: felicidad +2, energía -2
    public void jugarPelota() {
        felicidad = limitar(felicidad + 2);
        energia = limitar(energia - 2);
        hambre = limitar(hambre - 1);
    }

    // Ganar tirando de la cuerda: felicidad +2, monedas +2, energía -3
    public void ganarCuerda() {
        felicidad = limitar(felicidad + 2);
        dinero = dinero + 2;
        energia = limitar(energia - 3);
        hambre = limitar(hambre - 1);
    }

    // Perder tirando de la cuerda: felicidad -1, energía -2
    public void perderCuerda() {
        felicidad = limitar(felicidad - 1);
        energia = limitar(energia - 2);
        hambre = limitar(hambre - 1);
    }

    // ===== Estado =====

    // La mascota sigue viva mientras ningún valor llegue a 0
    public boolean estaViva() {
        return energia > 0 && hambre > 0 && felicidad > 0;
    }

    // Por qué ha muerto (solo se usa cuando ya está muerta)
    public String getCausaMuerte() {
        String causa = "";
        if (energia == 0) {
            causa = "agotamiento";
        } else if (hambre == 0) {
            causa = "hambre";
        } else {
            causa = "tristeza";
        }
        return causa;
    }

    // Mensaje según los valores (se mira de arriba a abajo)
    public String getMensajeEstado() {
        String mensaje;

        if (energia <= 3 && hambre <= 3 && felicidad <= 3) {
            mensaje = "😵 Está en las últimas...";
        } else if (felicidad > 7 && hambre > 4 && energia > 5) {
            mensaje = "😄 Feliz y activo";
        } else if (energia > 7 && hambre < 5) {
            mensaje = "🤪 Está hiperactivo";
        } else if (hambre <= 3) {
            mensaje = "😋 Tiene hambre, deberías darle de comer";
        } else if (energia <= 3) {
            mensaje = "😴 Está muy cansado, necesita dormir";
        } else if (felicidad <= 3) {
            mensaje = "😢 Está triste, juega con él";
        } else {
            mensaje = "🙂 Está bien";
        }

        return mensaje;
    }

    // Barra visual: por ejemplo, valor 4 -> ████░░░░░░
    public String barra(int valor) {
        String resultado = "";
        for (int i = 1; i <= 10; i++) {
            if (i <= valor) {
                resultado = resultado + "█";
            } else {
                resultado = resultado + "░";
            }
        }
        return resultado;
    }
}