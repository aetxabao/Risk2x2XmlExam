package edu.masanz.da.lmgi;

import edu.masanz.da.lmgi.utils.Exec;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Territorio {

    private String nombre;
    private int propietario;
    private int ejercitos;

    private Territorio vecino1;
    private Territorio vecino2;

    /**
     * Constructor que crea un territorio con un nombre, sin propietario y sin ejércitos
     * @param nombre Del territorio
     */
    public Territorio(String nombre) {
        this.nombre = nombre;
        this.propietario = 0;
        this.ejercitos = 0;
    }

    /**
     * Constructor que crea un territorio con un nombre, un propietario y un número de ejércitos
     * @param nombre Del territorio
     * @param propietario Id del jugador propietario del territorio
     * @param ejercitos Número de ejércitos en el territorio
     */
    public Territorio(String nombre, int propietario, int ejercitos) {
        this.nombre = nombre;
        this.propietario = propietario;
        this.ejercitos = ejercitos;
    }

    // region getters y setters

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPropietario() {
        return propietario;
    }

    public void setPropietario(int propietario) {
        this.propietario = propietario;
    }

    public int getEjercitos() {
        return ejercitos;
    }

    public void setEjercitos(int ejercitos) {
        this.ejercitos = ejercitos;
    }

    // endregion

    /**
     * Devuelve la referencia al territorio indicado con el parámetro n.
     * Si n es uno debe devolver el primer vecino, si es dos el siguiente, sino null.
     * En un futuro n podría ser hasta 6, por lo que se DEBE utilizar un SWITCH
     * @param n Indica el número del vecino. Actualmente 1 o 2.
     * @return Referencia al territorio correspondiente pudiendo ser null
     */
    public Territorio getVecino(int n) {
        // TODO 11: getVecino(n)
        return switch (n) {
            case 1 -> vecino1;
            case 2 -> vecino2;
            default -> null;
        };
    }

    /**
     * Asocia el vecino pasado como parámetro al territorio, en la posición n.
     * En un futuro n podría ser hasta 6, por lo que se DEBE utilizar un SWITCH
     * Si n es un valor que no existe (actualmente 1 o 2) no debe hacer nada.
     * @param n Indica el número del vecino. Actualmente 1 o 2.
     * @param vecino Referencia al territorio que es vecino del territorio actual
     */
    public void setVecino(int n, Territorio vecino) {
        // TODO 12: setVecino(n, vecino)
        switch (n) {
            case 1 -> this.vecino1 = vecino;
            case 2 -> this.vecino2 = vecino;
        }
    }

    /**
     * Resta n ejércitos al territorio de forma que
     * no pueda quedar con un número negativo de ejércitos
     * @param n Número de ejércitos a restar
     */
    public void pierdeEjercitos(int n) {
        ejercitos -= n;
        if (ejercitos < 0) {
            ejercitos = 0;
        }
    }

    /**
     * Comprobación de si el territorio tiene ejércitos
     */
    public boolean tieneEjercitos() {
        return ejercitos > 0;
    }

    /**
     * Genera una representación en XML del territorio
     * @return String con el XML
     */
    public String toXml() {
        String s = "<territorio>\n";
        s += "<nombre>" + nombre + "</nombre>\n";
        s += "<propietario>" + propietario + "</propietario>\n";
        s += "<ejercitos>" + ejercitos + "</ejercitos>\n";

        // TODO 13: toXml: incorporar vecinos
        // En un futuro los vecinos podrían ser de 1 hasta 6. De momento sólo hay 2.
        // Considerar la posibilidad de que el territorio no tenga vecinos o tenga uno o dos
        // Si el territorio no tiene vecinos, el elemento <vecinos> debería estar vacío
        // Si sólo tiene un vecino, tendrá un elemento <vecino> con el nombre del territorio
        // Si tiene dos vecinos, tendrá dos elementos <vecino> con los nombres de los territorios
        // Se puede ver código xml de ejemplo en: /doc/res/partidaNew1.xml
        s += "<vecinos>\n";
        if (vecino1 != null) s += "<vecino>" + vecino1.nombre + "</vecino>\n";
        if (vecino2 != null) s += "<vecino>" + vecino2.nombre + "</vecino>\n";
        s += "</vecinos>\n";

        s += "</territorio>\n";
        return s;
    }

    private static Logger log = LogManager.getLogger();// NO BORRAR NI COMENTAR
    public static void main(String[] args) {// NO BORRAR NI COMENTAR
        log.info(Exec.getHostName());// NO BORRAR NI COMENTAR

        Territorio t = new Territorio("Buztintxuri", 1, 4);
        String xml = t.toXml();
        System.out.println(xml);
    }

}
