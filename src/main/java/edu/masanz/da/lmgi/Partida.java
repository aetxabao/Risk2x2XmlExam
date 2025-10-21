package edu.masanz.da.lmgi;

import java.time.LocalDate;
import java.time.LocalTime;

public class Partida {

    private String fecha;
    private String horaIni;
    private String horaFin;

    private Jugadores jugadores;
    private Mapa mapa;
    private Jugadas jugadas;
    private String mapaIniXml;


    /**
     * Constructor que crea una partida que inicializa los atributos.
     * @param players
     * @param map
     */
    public Partida(Jugadores players, Mapa map) {
        LocalDate hoy = LocalDate.now();
        LocalTime ahora = LocalTime.now();
        fecha = hoy.toString();
        horaIni = ahora.toString();
        jugadores = players;
        mapa = map;
        mapaIniXml = mapa.toXml();
        jugadas = new Jugadas();
    }

    // region getters y setters
    public Jugador getJugador(int id) {
        return jugadores.getJugador(id);
    }

    public Mapa getMapa() {
        return mapa;
    }

    public Jugadores getJugadores() {
        return jugadores;
    }
    // endregion

    /**
     * Realiza un ataque entre dos territorios y devuelve la tirada resultante.
     * Añade el ataque a las jugadas de la partida.
     * @param nombreTerritorioAtacante Nombre del territorio atacante
     * @param nombreTerritorioDefensor Nombre del territorio defensor
     * @return Tirada resultante del ataque. Ej. <br/>
     * [5] [4] [3] <br/>
     * [6] [2] <br/>
     */
    public Tirada ataca(String nombreTerritorioAtacante, String nombreTerritorioDefensor) {
        Territorio territorioAtacante = mapa.getTerritorio(nombreTerritorioAtacante);
        Territorio territorioDefensor = mapa.getTerritorio(nombreTerritorioDefensor);
        Ataque ataque = new Ataque(territorioAtacante, territorioDefensor);
        Tirada tirada = ataque.ataca();
        jugadas.addAtaque(ataque);
        return tirada;
    }

    /**
     * Indica si un territorio puede atacar a otro.
     * Un territorio puede atacar a otro si son vecinos.
     * Considerando que cada territorio tiene dos vecinos.
     * Antes comprobar que el territorio atacante existe, si no existe devolver false.
     * @param nombreTerritorioAtacante Nombre del territorio atacante
     * @param nombreTerritorioDefensor Nombre del territorio defensor
     * @return true si el territorio atacante puede atacar al defensor, false en caso contrario.
     */
    public boolean puedeAtacar(String nombreTerritorioAtacante, String nombreTerritorioDefensor) {
        // TODO 41: puedeAtacar
        Territorio territorioAtacante = mapa.getTerritorio(nombreTerritorioAtacante);
        if (territorioAtacante == null) { return false; }
        if (territorioAtacante.getVecino(1).getNombre().equalsIgnoreCase(nombreTerritorioDefensor)) { return true; }
        if (territorioAtacante.getVecino(2).getNombre().equalsIgnoreCase(nombreTerritorioDefensor)) { return true; }
        return false;
    }

    /**
     * Indica que un jugador no ha realizado ningún ataque en su turno.
     * Añade un ataque nulo a las jugadas de la partida.
     */
    public void noAtaca() {
        // TODO 42: noAtaca
        jugadas.addAtaque(null);
    }

    /**
     * Indica si la partida ha terminado.
     * Si un jugador tiene todos los territorios, la partida ha terminado.
     * @return true si la partida ha terminado, false en caso contrario.
     */
    public boolean estaTerminada() {
        int n = mapa.getNumeroTerritorios();
        int cnt1 = cuantosTerritoriosSonDe(1);
        int cnt2 = cuantosTerritoriosSonDe(2);
        return cnt1 == n || cnt2 == n;
    }

    /**
     * Cuenta cuántos territorios son de un jugador.
     * @param idJugador Id del jugador
     * @return
     */
    public int cuantosTerritoriosSonDe(int idJugador) {
        int n = 0;
        if (mapa.getTerritorio(1).getPropietario() == idJugador) { n++; }
        if (mapa.getTerritorio(2).getPropietario() == idJugador) { n++; }
        if (mapa.getTerritorio(3).getPropietario() == idJugador) { n++; }
        if (mapa.getTerritorio(4).getPropietario() == idJugador) { n++; }
        return n;
    }

    /**
     * Devuelve el número de ataques realizados en la partida.
     * @return Número de ataques realizados en la partida.
     */
    public int cuantosAtaques() {
        return jugadas.cuantosAtaques();
    }

    /**
     * Devuelve la representación en XML de la partida.
     * @return String con la representación en XML de la partida.
     */
    public String toXml() {
        LocalTime ahora = LocalTime.now();
        horaFin = ahora.toString();
        String s = "<?xml version='1.0' encoding='UTF-8' ?>\n";
        s += "<partida \n" +
                "xmlns:xsi='http://www.w3.org/2001/XMLSchema-instance' \n" +
                "xsi:noNamespaceSchemaLocation='partidaNew.xsd' \n" +
                "fecha='" + fecha + "' \n";
        s += "horaIni='" + horaIni + "' \n";
        s += "horaFin='" + horaFin + "'>\n";
        s += jugadores.toXml();
        s += mapaIniXml;
        s += jugadas.toXml();
        s += "</partida>";
        return s;
    }

}
