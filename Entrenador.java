public class Entrenador {
    private String nombre;
    private int cantmiembros=0;
    private Rutina rutina;
    private String membresia;



    public Entrenador(String nombre,Rutina rutina, String membresia ){
        this.nombre=nombre;
        this.rutina=rutina;
        this.membresia=membresia;
    }

    public void addmiembro(){
        cantmiembros=cantmiembros+1;

    }
    public void removemiembro(){
        cantmiembros=cantmiembros-1;
    }

    // Setter y
    public void setCantmiembros(int cantmiembros) {
        this.cantmiembros = cantmiembros;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setRutina(Rutina rutina) {
        this.rutina = rutina;
    }
    public int getCantmiembros() {
        return cantmiembros;
    }
    public String getNombre() {
        return nombre;
    }
    public Rutina getRutina() {
        return rutina;
    }
    public void setMembresia(String membresia) {
        this.membresia = membresia;
    }
    public String getMembresia() {
        return membresia;
    }

    
    
}
