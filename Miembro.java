public class Miembro {
    private String nombre;
    private Rutina rutina;
    private Entrenador entrenador;
    private String membresia;

    public Miembro(String nombre, Rutina rutina, Entrenador entrenador, String membresia){
        this.nombre=nombre;
        this.rutina=rutina;
        this.entrenador=entrenador;
        this.membresia=membresia;
    }

    //Setter getters
    public void setEntrenador(Entrenador entrenador) {
        this.entrenador = entrenador;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setRutina(Rutina rutina) {
        this.rutina = rutina;
    }
    public Entrenador getEntrenador() {
        return entrenador;
    }
    public String getNombre() {
        return nombre;
    }
    public Rutina getRutina() {
        return rutina;
    }
    public void setMembresia(String membrecia) {
        this.membresia = membrecia;
    }
    public String getMembresia() {
        return membresia;
    }




    

    
}
