import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Controlador {
    ArrayList<Entrenador> entrenadores;
    ArrayList<Miembro> miembros;
    ArrayList<Entrenador> disponibles;
    Entrenador trainer;

    public Controlador() {
        entrenadores = new ArrayList<>();
        miembros = new ArrayList<>();
        disponibles = new ArrayList<>();
    }
    public void prin(){
        System.out.println(entrenadores);
    }

    public void addEntrenador(Entrenador entrenador){
        entrenadores.add(entrenador);
    }
    public void addMiembro(Miembro miembro){
        miembros.add(miembro);
    }

    public Entrenador asignarEntrenador(String membresia){
        disponibles.clear();
        for (Entrenador x : entrenadores) {
            if (x.getMembresia().equalsIgnoreCase(membresia)){// solo entrenadores con mismo tipo de membrecia
                disponibles.add(x);
            }

        }
        int min = Integer.MAX_VALUE;
        trainer=null;
        
        for(Entrenador x:disponibles){
            if (x.getCantmiembros()<min){
                min=x.getCantmiembros();
                trainer=x;
            }
        }
        trainer.addmiembro();
        return trainer;
    }

    public Miembro getMiembro(String nombre){
        Miembro x=null;
        for (Miembro y : miembros) {
            if(nombre.equals(y.getNombre())){
                return y;
            }
            
        }return x;
    }
    
    public Entrenador asignarOtroEntrenador(String membresia, Entrenador actual) {
    disponibles.clear();
    for (Entrenador x : entrenadores) {
        // mismo tipo de membresía, distinto entrenador y distinta rutina
        if (x.getMembresia().equalsIgnoreCase(membresia) 
            && x != actual 
            && !x.getRutina().getTipo().equals(actual.getRutina().getTipo())) {
            disponibles.add(x);
        }
    }

    if (disponibles.isEmpty()) {
        return actual; // no hay otro entrenador válido
    }

    // Buscar el menos cargado entre los candidatos
    Entrenador masVacio = disponibles.get(0);
    for (Entrenador x : disponibles) {
        if (x.getCantmiembros() < masVacio.getCantmiembros()) {
            masVacio = x;
        }
    }
    return masVacio;
}
    public void simularDia() {
    for (Miembro m : miembros) {
        Entrenador actual = m.getEntrenador();
        Entrenador nuevo = asignarOtroEntrenador(m.getMembresia(), actual);

        if (nuevo != null && nuevo != actual) {
            // actualizar contadores
            actual.removemiembro();
            nuevo.addmiembro();

            // actualizar datos del miembro
            m.setEntrenador(nuevo);
            m.setRutina(nuevo.getRutina());

            System.out.println("Miembro " + m.getNombre() +
                " cambió de entrenador " + actual.getNombre() +
                " a " + nuevo.getNombre() +
                " con rutina " + nuevo.getRutina());
        } else {
            System.out.println("El miembro " + m.getNombre() +
                " no cambió porque no hay entrenador con rutina distinta disponible.");
        }
    }
    }

    public void reporteRutinaMasPracticada() {
    HashMap<String, Integer> contador = new HashMap<>();

    for (Miembro m : miembros) {
        String rutina = m.getRutina().getTipo().toString();
        contador.put(rutina, contador.getOrDefault(rutina, 0) + 1);
    }

    if (contador.isEmpty()) {
        System.out.println("No hay rutinas registradas.");
        return;
    }

    String masPopular = null;
    int max = 0;

    for (Map.Entry<String, Integer> entry : contador.entrySet()) {
        if (entry.getValue() > max) {
            masPopular = entry.getKey();
            max = entry.getValue();
        }
    }

    System.out.println("La rutina más practicada es: " + masPopular + " con " + max + " practicantes.");
}

public void reporteRutinasActivas() {
    HashSet<String> activas = new HashSet<>();

    for (Miembro m : miembros) {
        activas.add(m.getRutina().getTipo().toString());
    }

    System.out.println("Número total de rutinas activas: " + activas.size());
    System.out.println("Rutinas activas: " + activas);
}

public void reporteEntrenadorConMasAlumnos() {
    if (entrenadores.isEmpty()) {
        System.out.println("No hay entrenadores registrados.");
        return;
    }

    Entrenador top = entrenadores.get(0);
    for (Entrenador e : entrenadores) {
        if (e.getCantmiembros() > top.getCantmiembros()) {
            top = e;
        }
    }

    System.out.println("El entrenador con más alumnos es: " + top.getNombre() +
                       " con " + top.getCantmiembros() + " alumnos.");
}







    


    
}
