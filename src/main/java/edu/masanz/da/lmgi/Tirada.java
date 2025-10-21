package edu.masanz.da.lmgi;

public class Tirada {

    private Dados dadosAtacante;
    private Dados dadosDefensor;

    /**
     * Crea una tirada con el número de dados del atacante y del defensor
     * @param numDadosAtacante Número de dados del atacante (1, 2 o 3)
     * @param numDadosDefensor Número de dados del defensor (1 o 2)
     */
    public Tirada(int numDadosAtacante, int numDadosDefensor) {
        dadosAtacante = new Dados(numDadosAtacante);
        dadosDefensor = new Dados(numDadosDefensor);
    }

    // region getters y setters
    public Dados getDadosAtacante() {
        return dadosAtacante;
    }

    public Dados getDadosDefensor() {
        return dadosDefensor;
    }
    // endregion

    /**
     * Devuelve el número de dados en los que gana el atacante
     * @return Número de dados en los que gana el atacante
     */
    public int cuantosGanaAtacante() {
        return dadosAtacante.gana(dadosDefensor);
    }

    /**
     * Devuelve el número de dados en los que pierde el atacante
     * @return Número de dados en los que pierde el atacante
     */
    public int cuantosPierdeAtacante() {
        int n = dadosDefensor.cuantosValores();
        int g = cuantosGanaAtacante();
        int p = n - g;
        return p;
    }

    /**
     * Devuelve la representación en XML de la tirada
     * @return String con el XML de la tirada
     */
    public String toXml() {
        String s = "<tirada>\n";
        s += dadosAtacante.toXml();
        s += dadosDefensor.toXml();
        s += "</tirada>\n";
        return s;
    }

    /**
     * Devuelve la representación en String de la tirada. Ej. <br/>
     * [5] [4] [3] <br/>
     * [6] [2] <br/>
     * @return String con la representación de la tirada
     */
    public String toString() {
        String s = "";
        s += dadosAtacante.toString() + '\n';
        s += dadosDefensor.toString() + '\n';
        return s;
    }

    public static void main(String[] args) {
        Tirada t1 = new Tirada(3,2);
        System.out.println(t1.toXml());
        System.out.println(t1);
    }

}
