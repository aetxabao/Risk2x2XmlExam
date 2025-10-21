package edu.masanz.da.lmgi;

public class Jugadores {

    private Jugador jugador1;

    private Jugador jugador2;

    /**
     * Crea un objeto Jugadores con dos jugadores
     * @param player1 Jugador 1
     * @param player2 Jugador 2
     */
    public Jugadores(Jugador player1, Jugador player2) {
        jugador1 = player1;
        jugador2 = player2;
    }

    /**
     * Asigna un jugador a la posición indicada (jugador1 o jugador2)
     * @param pos Posición del jugador (1 o 2)
     * @param jugador Jugador a asignar
     */
    public void setJugador(int pos, Jugador jugador) {
        if (pos==1) {
            jugador1 = jugador;
        }
        if (pos==2) {
            jugador2 = jugador;
        }
    }

    /**
     * Devuelve el jugador indicado por su id
     * @param id Id del jugador a buscar
     * @return Jugador o null si no existe
     */
    public Jugador getJugador(int id) {
        if (jugador1 != null && jugador1.getId() == id) {
            return jugador1;
        }
        if (jugador2 != null && jugador2.getId() == id) {
            return jugador2;
        }
        return null;
    }

    /**
     * Devuelve la representación en XML de los jugadores
     * @return String con el XML de los jugadores
     */
    public String toXml() {
        String s = "<jugadores>\n";
        if (jugador1 != null) { s+= jugador1.toXml();}
        if (jugador2 != null) { s+= jugador2.toXml();}
        s += "</jugadores>\n";
        return s;
    }

    public static void main(String[] args) {
        Jugador j1 = new Jugador(1, "Mikel");
        Jugador j2 = new Jugador(2, "Laura");
        Jugadores js = new Jugadores(j1, j2);
        System.out.println(js.toXml());
    }

}
