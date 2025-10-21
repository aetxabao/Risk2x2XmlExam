package edu.masanz.da.lmgi;

/**
 * Clase que simula el lanzamiento de hasta tres dados.
 * Los valores se guardan ordenados de mayor a menor.
 * Permite comparar dos tiradas de dados.
 */
public class Dados {

    private int v1;
    private int v2;
    private int v3;

    /**
     * Constructor que crea un objeto Dados sin valores (0, 0, 0).
     */
    public Dados() {
        v1 = 0;
        v2 = 0;
        v3 = 0;
    }

    /**
     * Constructor que crea un objeto Dados lanzando n dados (1, 2 o 3).
     * @param n número de dados a lanzar (1, 2 o 3)
     */
    public Dados(int n) {
        if (n > 0) {
            tirarDado();
        }
        if (n > 1) {
            tirarDado();
        }
        if (n > 2) {
            tirarDado();
        }
    }

    /**
     * Constructor que crea un objeto Dados con los valores indicados.
     * @param d1
     * @param d2
     * @param d3
     */
    public Dados(int d1, int d2, int d3) {
        if (d1>0) { meter(d1); }
        if (d2>0) { meter(d2); }
        if (d3>0) { meter(d3); }
    }

    /**
     * Lanza un dado y guarda su valor.
     */
    public void tirarDado() {
        int valor = (int)(Math.random()*6)+1;
        meter(valor);
    }


    /**
     * Lanza n dados (1, 2 o 3) y guarda sus valores.
     * @param n número de dados a lanzar (1, 2 o 3)
     */
    public void tirarDados(int n) {
        v1 = 0;
        v2 = 0;
        v3 = 0;
        if (n > 0) {
            tirarDado();
        }
        if (n > 1) {
            tirarDado();
        }
        if (n > 2) {
            tirarDado();
        }
    }

    /**
     * Mete un valor en la lista de valores v1, v2 y v3
     * manteniendo el orden v1 >= v2 >= v3.<br/>
     * Ej. si se crea una instancia de dados con el constructor sin parámetros
     * y se llama a meter(4), meter(6), meter(2) la secuencia de valores
     * será: (0,0,0) -> (4,0,0) -> (6,4,0) -> (6,4,2)
     * @param v valor a meter (1..6)
     */
    public void meter( int v ) {
        if (v1 < v) {
            v3 = v2;
            v2 = v1;
            v1 = v;
        }else {
            if (v2 < v) {
                v3 = v2;
                v2 = v;
            }else {
                v3 = v;
            }
        }
    }

    /**
     * Devuelve el número de valores distinto de cero que tiene el objeto (0..3).
     * @return número de valores distintos de cero (0..3)
     */
    public int cuantosValores() {
        int c = 0;
        if (v1>0) { c++; }
        if (v2>0) { c++; }
        if (v3>0) { c++; }
        return c;
    }

    /**
     * Compara los valores de este objeto con los de otro objeto Dados.
     * Compara v1 con v1, v2 con v2 y v3 con v3 si existen.
     * Cada vez que el valor de este objeto es mayor que el del otro
     * se suma 1 al contador.
     * @param d2 objeto Dados a comparar
     * @return número de valores en los que este objeto es mayor que d2 (0..3)
     */
    public int gana(Dados d2) {
        int n = 0;
        if (v1 > d2.v1 && d2.v1 > 0) { n++; }
        if (v2 > d2.v2 && d2.v2 > 0) { n++; }
        if (v3 > d2.v3 && d2.v3 > 0) { n++; }
        return n;
    }

    /**
     * Devuelve una representación en XML de los valores del objeto.
     * @return cadena con la representación en XML
     */
    public String toXml() {
        String s = "<dados>\n";
        if (v1>0) s += "<valor>" + v1 + "</valor>\n";
        if (v2>0) s += "<valor>" + v2 + "</valor>\n";
        if (v3>0) s += "<valor>" + v3 + "</valor>\n";
        s += "</dados>\n";
        return s;
    }

    /**
     * Devuelve una representación textual de los valores del objeto. Ej. <br/>
     * [6] [4] [1] <br/>
     * o <br/>
     * [4] [3] <br/>
     * @return cadena con la representación de los valores
     */
    public String toString() {
        String s = "";
        if (v1>0) s += "[" + v1 + "] ";
        if (v2>0) s += "[" + v2 + "] ";
        if (v3>0) s += "[" + v3 + "] ";
        return s;
    }


    public static void main(String[] args) {

        Dados d1 = new Dados();
        d1.tirarDados(3);
        System.out.println(d1.toXml());

        Dados d2 = new Dados();
        d2.tirarDados(2);
        System.out.println(d2.toXml());

        System.out.println(d1);
        System.out.println(d2);

        int n = d1.gana(d2);
        System.out.println("la primera tirada gana " + n + " veces");

    }

}
