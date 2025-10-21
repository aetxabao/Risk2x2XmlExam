package edu.masanz.da.lmgi;

public class Ataque {

    private int idJugadorAtacante;
    private int idJugadorDefensor;

    private Territorio territorioAtacante;
    private Territorio territorioDefensor;

    private Tirada tirada;

    /**
     * Constructor que define un ataque entre dos territorios.
     * El ataque no se ejecuta hasta que se llame al método ataca().
     * Esto no hay que hacerlo en el constructo,
     * solo hay que iniciar los atributos.
     * @param atacante Territorio atacante
     * @param defensor Territorio defensor
     */
    public Ataque(Territorio atacante, Territorio defensor) {
        idJugadorAtacante = atacante.getPropietario();
        idJugadorDefensor = defensor.getPropietario();
        territorioAtacante = atacante;
        territorioDefensor = defensor;
    }

    /**
     * Devuelve la tirada resultante del ataque.
     * @return tirada Resultado del ataque
     * (puede ser null si no se ha atacado aún)
     */
    public Tirada getTirada() {
        return tirada;
    }

    /**
     * Realiza el ataque entre los dos territorios.
     * El atacante puede tirar 1, 2 o 3 dados dependiendo de sus ejércitos.
     * El defensor puede tirar 1 o 2 dados dependiendo de sus ejércitos.
     * La tirada se define con la cantidad de estos dados.
     * Se deben restar los ejércitos perdidos a cada territorio.
     * Si un territorio se queda sin ejércitos, cambia de propietario y se le asigna 1 ejército.
     * @return Tirada resultado del ataque
     */
    public Tirada ataca() {
        int n1;
        if (territorioAtacante.getEjercitos() > 2) {
            n1 = 3;
        } else if (territorioAtacante.getEjercitos() == 2) {
            n1 = 2;
        } else {
            n1 = 1;
        }
        int n2;
        if (territorioDefensor.getEjercitos() > 1) {
            n2 = 2;
        } else {
            n2 = 1;
        }
        tirada = new Tirada(n1, n2);
        int g = tirada.cuantosGanaAtacante();
        int p = tirada.cuantosPierdeAtacante();
        territorioAtacante.pierdeEjercitos(p);
        territorioDefensor.pierdeEjercitos(g);
        if (!territorioAtacante.tieneEjercitos()) {
            territorioAtacante.setPropietario(territorioDefensor.getPropietario());
            territorioAtacante.setEjercitos(1);
        }
        if (!territorioDefensor.tieneEjercitos()) {
            territorioDefensor.setPropietario(territorioAtacante.getPropietario());
            territorioDefensor.setEjercitos(1);
        }
        return tirada;
    }

    /**
     * Devuelve la representación en XML del ataque.
     * @return String con el XML del ataque
     */
    public String toXml() {
      String s  = "<ataque>\n";
      s += accionXml("ataca", idJugadorAtacante, territorioAtacante.getNombre());
      s += accionXml("defiende", idJugadorDefensor, territorioDefensor.getNombre());
      if (tirada != null) {
          s += tirada.toXml();
      }
      s += territorioAtacante.toXml();
      s += territorioDefensor.toXml();
      s += "</ataque>\n";
      return s;
    }

    /**
     * Devuelve la representación en XML de una acción (ataca o defiende).
     * @param accion Nombre de la acción (ataca o defiende)
     * @param jugador Id del jugador que realiza la acción
     * @param territorio Nombre del territorio sobre el que se realiza la acción
     * @return String con el XML de la acción
     */
    private String accionXml(String accion, int jugador, String territorio) {
        String s = "<" + accion + ">\n";
        s += "<jugador>" + jugador + "</jugador>\n";
        s += "<territorio>" + territorio + "</territorio>\n";
        s += "</" + accion + ">\n";
        return s;
    }

    public static void main(String[] args) {
        Territorio t1 = new Territorio("Buztintxuri", 1, 3);
        Territorio t2 = new Territorio("Arrosadia", 2, 2);
        Ataque a1 = new Ataque(t1, t2);
        Tirada tirada1 = a1.ataca();
        System.out.println(a1.toXml());
        System.out.println(tirada1);
    }

}
