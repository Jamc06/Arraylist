public class Rutina {

    // Definimos el enum dentro de la clase
    public enum Tipo {
        PECHO,
        ESPALDA,
        PIERNA,
        BRAZO,
        FULL_BODY
    }
    // Atributo de tipo enum
    private Tipo tipo;

    // Constructor
    public Rutina(Tipo tipo) {
        this.tipo = tipo;
    }
    // Getter
    public Tipo getTipo() {
        return tipo;
    }

    // Setter
    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    // Para mostrar la rutina
    @Override
    public String toString() {
        return "Rutina: " + tipo;
    }
}
