package edu.masanz.da.lmgi;

import edu.masanz.da.lmgi.utils.Exec;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Jugadas {

    private int contador;
    private Ataque ataque1;
    private Ataque ataque2;
    private Ataque ataque3;
    private Ataque ataque4;
    private Ataque ataque5;
    private Ataque ataque6;
    private Ataque ataque7;
    private Ataque ataque8;
    private Ataque ataque9;
    private Ataque ataque10;


    /**
     * Método que añade un ataque a la lista de ataques.
     * Dependiendo del valor del contador, se añade a una variable u otra.
     * El contador se incrementa en 1 cada vez que se añade un ataque.
     * Sólo puede haber hasta 10 ataques.
     * @param ataque Ataque a añadir
     */
    public void addAtaque(Ataque ataque) {
        contador++;
        switch (contador) {
            case 1:
                ataque1 = ataque;
                break;
            case 2:
                ataque2 = ataque;
                break;
            case 3:
                ataque3 = ataque;
                break;
            case 4:
                ataque4 = ataque;
                break;
            case 5:
                ataque5 = ataque;
                break;
            case 6:
                ataque6 = ataque;
                break;
            case 7:
                ataque7 = ataque;
                break;
            case 8:
                ataque8 = ataque;
                break;
            case 9:
                ataque9 = ataque;
                break;
            case 10:
                ataque10 = ataque;
                break;
        }
    }

    /**
     * Devuelve el número de ataques realizados
     * @return Número de ataques realizados
     */
    public int cuantosAtaques() {
        return contador;
    }

    /**
     * Devuelve la representación en XML de las jugadas
     * @return String con el XML de las jugadas
     */
    public String toXml() {
        String s = "<jugadas>\n";
        // TODO 31: toXml: incorporar noAtaca (ataque null pero contador cuenta)
        // Considera que el atributo contador refleja el número de ataques realizados y fallidos
        // Una partida fallida podría tener el contador a 0 y no habría elementos dentro de <jugadas>
        // Si hay 8 jugadas y no se ataca la primera, segunda y cuarta vez, se debe añadir <noAtaca/>
        // en esas posiciones, y el resto de ataques en las posiciones 3, 5, 6, 7 y 8 con su método toXml()
        // exceptuando el 9 y 10 que no existen, en este caso contador valdría 8
        // el XML tendrá 3 elementos noAtaca y 5 elementos ataque. Puedes ver el ejemplo de partidaNew1 en /doc/res/
        // Si el contador llega a 10, la suma de elementos ataque y noAtaca debe ser 10
        if (ataque1 != null) { s += ataque1.toXml(); } else if (contador >= 1) { s += noAtacaXml(); }
        if (ataque2 != null) { s += ataque2.toXml(); } else if (contador >= 2) { s += noAtacaXml(); }
        if (ataque3 != null) { s += ataque3.toXml(); } else if (contador >= 3) { s += noAtacaXml(); }
        if (ataque4 != null) { s += ataque4.toXml(); } else if (contador >= 4) { s += noAtacaXml(); }
        if (ataque5 != null) { s += ataque5.toXml(); } else if (contador >= 5) { s += noAtacaXml(); }
        if (ataque6 != null) { s += ataque6.toXml(); } else if (contador >= 6) { s += noAtacaXml(); }
        if (ataque7 != null) { s += ataque7.toXml(); } else if (contador >= 7) { s += noAtacaXml(); }
        if (ataque8 != null) { s += ataque8.toXml(); } else if (contador >= 8) { s += noAtacaXml(); }
        if (ataque9 != null) { s += ataque9.toXml(); } else if (contador >= 9) { s += noAtacaXml(); }
        if (ataque10 != null) { s += ataque10.toXml(); } else if (contador >= 10) { s += noAtacaXml(); }
        s += "</jugadas>\n";
        return s;
    }

    private String noAtacaXml() {
        return "<noAtaca/>\n";
    }

    private static Logger log = LogManager.getLogger();// NO BORRAR NI COMENTAR
    public static void main(String[] args) {// NO BORRAR NI COMENTAR
        log.info(Exec.getHostName());// NO BORRAR NI COMENTAR

        Territorio t1 = new Territorio("Buztintxuri", 1, 4);
        Territorio t2 = new Territorio("Arrosadia", 2, 3);
        Jugadas jugadas = new Jugadas();
        Ataque a1 = new Ataque(t1, t2);
        Tirada tirada = a1.ataca();
        jugadas.addAtaque(a1);

        System.out.println(jugadas.toXml());

        System.out.println(tirada);
    }
}
