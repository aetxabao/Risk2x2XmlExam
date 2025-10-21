package edu.masanz.da.lmgi;

public class Jugador {

    private int id;
    private String nombre;

    /**
     * Constructor que crea un jugador con un id y un nombre
     * @param id Identificador del jugador
     * @param nombre Nombre del jugador
     */
    public Jugador(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    // region getters y setters
    public int getId(){
        return id;
    }

    public String getNombre() {
        return nombre;
    }
    // endregion

    /**
     * Devuelve la representación en XML del jugador
     * @return String con el XML del jugador
     */
    public String toXml() {
        return "<jugador id=\"" + id + "\">" + nombre + "</jugador>\n";
    }

    public static void main(String[] args) {
        Jugador j = new Jugador(1, "Mikel");
        System.out.println(j.toXml());
    }

}
