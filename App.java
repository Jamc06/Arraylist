import java.util.Scanner;
/*Arreglos
Es un programna que lleva el manejo de un gimnasio de manera automatica
Cada entrenador se le asignan los miembros, segun la cantidad de miembros que ya atiendan, se prioriza asignar nuevos miembros al trainer mas libre.
Se hacen reportes de los ejercicios mas activos en el gym y del entrenador con mas miembros.

 * Terminado el 30/08/2025 
 * Procesos pendientes: Agregar costo o suscripcion de las membresias
 * 
 */
public class App {
    public static void main(String[] args) throws Exception {
     
        Scanner scanner= new Scanner(System.in);
        int op=0;
        String nombre,membresia;
        Entrenador entrenador;
        Miembro miembro;

        Controlador controlador=new Controlador();


        // Crear entrenadores
        controlador.addEntrenador(new Entrenador("EntrenadorB1", new Rutina(Rutina.Tipo.PECHO), "Basic"));
        controlador.addEntrenador(new Entrenador("EntrenadorB2", new Rutina(Rutina.Tipo.ESPALDA), "Basic"));
        controlador.addEntrenador(new Entrenador("EntrenadorB3", new Rutina(Rutina.Tipo.PIERNA), "Basic"));
        controlador.addEntrenador(new Entrenador("EntrenadorB4", new Rutina(Rutina.Tipo.BRAZO), "Basic"));
        controlador.addEntrenador(new Entrenador("EntrenadorB5", new Rutina(Rutina.Tipo.FULL_BODY), "Basic"));
        controlador.addEntrenador(new Entrenador("EntrenadorB6", new Rutina(Rutina.Tipo.PECHO), "Basic"));
        controlador.addEntrenador(new Entrenador("EntrenadorB7", new Rutina(Rutina.Tipo.ESPALDA), "Basic"));
        controlador.addEntrenador(new Entrenador("EntrenadorB8", new Rutina(Rutina.Tipo.PIERNA), "Basic"));

        controlador.addEntrenador(new Entrenador("EntrenadorG1", new Rutina(Rutina.Tipo.PECHO), "Gold"));
        controlador.addEntrenador(new Entrenador("EntrenadorG2", new Rutina(Rutina.Tipo.ESPALDA), "Gold"));
        controlador.addEntrenador(new Entrenador("EntrenadorG3", new Rutina(Rutina.Tipo.PIERNA), "Gold"));
        controlador.addEntrenador(new Entrenador("EntrenadorG4", new Rutina(Rutina.Tipo.BRAZO), "Gold"));

        controlador.addEntrenador(new Entrenador("EntrenadorD1", new Rutina(Rutina.Tipo.PECHO), "Diamond"));
        controlador.addEntrenador(new Entrenador("EntrenadorD2", new Rutina(Rutina.Tipo.ESPALDA), "Diamond"));
        controlador.addEntrenador(new Entrenador("EntrenadorD3", new Rutina(Rutina.Tipo.PIERNA), "Diamond"));
        controlador.addEntrenador(new Entrenador("EntrenadorD4", new Rutina(Rutina.Tipo.FULL_BODY), "Diamond"));
        
        // Crear miembros 
        for (int i = 1; i <= 15; i++) {
            Entrenador e = controlador.asignarEntrenador("Basic");
            Miembro m = new Miembro("MiembroB" + i, e.getRutina(), e, "Basic");
            controlador.addMiembro(m);
        }

        // Crear miembros 
        for (int i = 1; i <= 8; i++) {
            Entrenador e = controlador.asignarEntrenador("Gold");
            Miembro m = new Miembro("MiembroG" + i, e.getRutina(), e, "Gold");
            controlador.addMiembro(m);
        }

        // Crear miembros 
        for (int i = 1; i <= 2; i++) {
            Entrenador e = controlador.asignarEntrenador("Diamond");
            Miembro m = new Miembro("MiembroD" + i, e.getRutina(), e, "Diamond");
            controlador.addMiembro(m);
        }

        
        while (op!=6){
            System.out.println("Bienvenido \n"+
            "1. Inscribirse al gym \n"+
            "2. Cambiar tipo de membrecia \n"+
            "3. Simulacion de paso de dia \n"+
            "4. Reportes\n"+
            "5. Consultar rutina \n"+
            "6. salir");
            op=scanner.nextInt();
            scanner.nextLine();


            switch (op) {
                case 1:
                System.out.println("Ingrese su nombre");
                nombre=scanner.nextLine();
                membresia="";
             boolean valida = false;
                while (!valida) {
                    System.out.println("Ingrese el  tipo de membresía que desea:\nBasic\nGold\nDiamond");
                    membresia = scanner.nextLine();
                    if (membresia.equals("Basic") ||
                        membresia.equals("Gold") ||
                        membresia.equals("Diamond")) {
                        valida = true;
                    } else {
                        System.out.println("Opción inválida, por favor ingrese Basic, Gold o Diamond.");
                }
                    }
                
                



                System.out.println("Gracias por inscribirse su entrenador y rutina han sido asignados automaticamente");
                entrenador=controlador.asignarEntrenador(membresia);
                if (entrenador == null) {
                        System.out.println("Lo sentimos, no hay entrenadores disponibles para esa membresía.");
                } else {
                        System.out.println("Su entrenador asignado es: " + entrenador.getNombre());}
                miembro=new Miembro(nombre,entrenador.getRutina(),entrenador,membresia);
                controlador.addMiembro(miembro);
                System.out.println("Listo has sido inscrito a nuestro sistema");
                System.out.println("Tu rutina para hoy es "+ entrenador.getRutina());
                                  
                    break;


                    //Case 2
                case 2:

                System.out.println("Ingrese su nombre para verificar su membrecia");
                nombre=scanner.nextLine();
                miembro=controlador.getMiembro(nombre);
                if (miembro==null){
                    System.out.println("No hay datos");
                }else{
                System.out.println("Su rutina actual es "+miembro.getRutina());     


                System.out.println("Ingrese su nombre para verificar su membrecia");
                nombre=scanner.nextLine();
                miembro=controlador.getMiembro(nombre);
                System.out.println("Su mebresia actual es "+miembro.getMembresia());
                
                boolean valido = false;

                while (!valido) {
                    System.out.println("Ingrese el nuevo tipo de membresía que desea:\nBasic\nGold\nDiamond");
                    membresia = scanner.nextLine();

                    if (membresia.equals("Basic") ||
                        membresia.equals("Gold") ||
                        membresia.equals("Diamond")) {
                        valido = true;
                    } else {
                        System.out.println("Opción inválida, por favor ingrese Basic, Gold o Diamond.");
                }
                    }
                    System.out.println("Se te asignara un nuevo entrenador");
                    
                    entrenador=controlador.asignarEntrenador(miembro.getMembresia());
                    if (entrenador == null) {
                        System.out.println("Lo sentimos, no hay entrenadores disponibles para esa membresía.");
                    } else {
                        System.out.println("Su entrenador asignado es: " + entrenador.getNombre());}
                    miembro.setEntrenador(entrenador);
                    miembro.setRutina(entrenador.getRutina());}


                    break;
                case 3:
                    System.out.println("Simulación de paso de un día:");
                    controlador.simularDia();
                        break;
                
                case 4:
                System.out.println("Reportes:");
                controlador.reporteRutinaMasPracticada();
                controlador.reporteRutinasActivas();
                controlador.reporteEntrenadorConMasAlumnos();
                    break;
                
                case 5:
                System.out.println("Ingrese su nombre para verificar su membrecia");
                nombre=scanner.nextLine();
                miembro=controlador.getMiembro(nombre);
                if (miembro==null){
                    System.out.println("No hay datos");
                }else{
                System.out.println("Su rutina actual es "+miembro.getRutina());
                    
                }

                break;
                case 6:
                System.out.println("ADIOS");
                    break;
            
                default:
                    break;
            }
        }

    }
}
