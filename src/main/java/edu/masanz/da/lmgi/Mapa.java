package edu.masanz.da.lmgi;

import edu.masanz.da.lmgi.utils.Exec;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Mapa {
    private Territorio t1;
    private Territorio t2;
    private Territorio t3;
    private Territorio t4;

    /**
     * Devuelve el número de territorios que contiene el mapa.
     * Inicialmente es 0 y puede llegar a 4.
     * @return Número de territorios (0 a 4)
     */
    public int getNumeroTerritorios() {
        int n = 0;
        if (t1 == null) {
            n++;
        } else if (t2 == null) {
            n++;
        } else if (t3 == null) {
            n++;
        } else if (t4 == null) {
            n++;
        }
        return n;
    }

    /**
     * Añade un territorio al mapa. Si ya hay 4 territorios, no hace nada.
     * @param t Territorio a añadir
     */
    public void add(Territorio t) {
        if (t1 == null) {
            t1 = t;
        } else if (t2 == null) {
            t2 = t;
        } else if (t3 == null) {
            t3 = t;
        } else if (t4 == null) {
            t4 = t;
        }
    }

    /**
     * Devuelve el territorio indicado por su número (1 a 4).
     * Si el número no es válido, devuelve null.<br/>
     * Utiliza un switch.
     * @param num Número del territorio (1 a 4)
     * @return Territorio o null si no existe
     */
    public Territorio getTerritorio(int num) {
        switch (num) {
            case 1:
                return t1;
            case 2:
                return t2;
            case 3:
                return t3;
            case 4:
                return t4;
            default:
                return null;
        }
    }

    /**
     * Devuelve el territorio indicado por su nombre (ignora mayúsculas/minúsculas).<br/>
     * Si no existe, devuelve null.<br/>
     * @param nombre Nombre del territorio
     * @return Territorio o null si no existe
     */
    public Territorio getTerritorio(String nombre) {
        if (t1 != null && nombre.equalsIgnoreCase(t1.getNombre())) { return t1; }
        if (t2 != null && nombre.equalsIgnoreCase(t2.getNombre())) { return t2; }
        if (t3 != null && nombre.equalsIgnoreCase(t3.getNombre())) { return t3; }
        if (t4 != null && nombre.equalsIgnoreCase(t4.getNombre())) { return t4; }
        return null;
    }

    /**
     * Devuelve el número total de ejércitos que tiene un jugador en el mapa.
     * Se supone que los 4 territorios ya existen.
     * @param idJugador Identificador del jugador
     * @return Número de ejércitos del jugador en el mapa
     */
    public int getEjercitos(int idJugador) {
        // TODO 21: getEjercitos
        int n = 0;
        if (t1.getPropietario() == idJugador) { n += t1.getEjercitos(); }
        if (t2.getPropietario() == idJugador) { n += t2.getEjercitos(); }
        if (t3.getPropietario() == idJugador) { n += t3.getEjercitos(); }
        if (t4.getPropietario() == idJugador) { n += t4.getEjercitos(); }
        return n;
    }

    /**
     * Establece los vecinos de los territorios del mapa.
     * El primer territorio tiene como vecinos el segundo y el tercero.
     * El segundo territorio tiene como vecinos el primero y el cuarto.
     * El tercer territorio tiene como vecinos el primero y el cuarto.
     * El cuarto territorio tiene como vecinos el segundo y el tercero.
     * Se supone que los 4 territorios ya existen.
     */
    public void setVecinos() {
        // TODO 22: setVecinos
        t1.setVecino(1, t2);
        t1.setVecino(2, t3);
        t2.setVecino(1, t1);
        t2.setVecino(2, t4);
        t3.setVecino(1, t1);
        t3.setVecino(2, t4);
        t4.setVecino(1, t2);
        t4.setVecino(2, t3);
    }

    /**
     * Devuelve la representación en XML del mapa y sus territorios.
     * @return String con el XML del mapa
     */
    public String toXml() {
        String s = "<mapa>\n";
        s += t1.toXml();
        s += t2.toXml();
        s += t3.toXml();
        s += t4.toXml();
        s += "</mapa>\n";
        return s;
    }

    private static Logger log = LogManager.getLogger();// NO BORRAR NI COMENTAR
    public static void main(String[] args) {// NO BORRAR NI COMENTAR
        log.info(Exec.getHostName());// NO BORRAR NI COMENTAR

        Mapa m = new Mapa();
        m.add(new Territorio("Buztintxuri", 1, 4));
        m.add(new Territorio("Arrosadia", 2, 3));
        m.add(new Territorio("Txantrea", 1, 3));
        m.add(new Territorio("Iturrama", 2, 4));
        String xml = m.toXml();
        System.out.println(xml);
    }

}
