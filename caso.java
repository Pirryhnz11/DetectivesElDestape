import java.util.ArrayList;

public class Caso {
    // Propiedades
    private int numeroCaso;
    private String nombreCaso;
    private Detective detectiveResponsable;
    private ArrayList<Sospechoso> listaSospechosos;
    
    // Constructor
    public Caso(int numeroCaso, String nombreCaso, Detective detectiveResponsable) {
        this.numeroCaso = numeroCaso;
        this.nombreCaso = nombreCaso;
        this.detectiveResponsable = detectiveResponsable;
        this.listaSospechosos = new ArrayList<>();
    }
    
    // Método para agregar un sospechoso al caso
    public void agregarSospechoso(Sospechoso sospechoso) {
        listaSospechosos.add(sospechoso);
        System.out.println("Sospechoso " + sospechoso.getNombre() + " agregado al caso.");
    }
    
    // Método para buscar un sospechoso por nombre
    public Sospechoso buscarSospechosoPorNombre(String nombre) {
        for (Sospechoso s : listaSospechosos) {
            if (s.getNombre().equalsIgnoreCase(nombre)) {
                return s;
            }
        }
        return null; // No encontrado
    }
    
    // Método equals para comparar casos (verifica si un sospechoso ya está registrado)
    public boolean sospechosoDuplicado(Sospechoso nuevoSospechoso) {
        for (Sospechoso s : listaSospechosos) {
            if (s.getNombre().equalsIgnoreCase(nuevoSospechoso.getNombre()) && 
                s.getEdad() == nuevoSospechoso.getEdad()) {
                return true; // Ya existe un sospechoso similar
            }
        }
        return false;
    }
    
    // Método para mostrar todos los sospechosos del caso
    public void mostrarSospechosos() {
        if (listaSospechosos.isEmpty()) {
            System.out.println("No hay sospechosos registrados en este caso.");
        } else {
            System.out.println("\n=== Sospechosos del Caso #" + numeroCaso + " ===");
            for (int i = 0; i < listaSospechosos.size(); i++) {
                System.out.println("\nSospechoso " + (i + 1) + ":");
                System.out.println(listaSospechosos.get(i));
            }
        }
    }
    
    // Getters y Setters
    public int getNumeroCaso() {
        return numeroCaso;
    }
    
    public String getNombreCaso() {
        return nombreCaso;
    }
    
    public Detective getDetectiveResponsable() {
        return detectiveResponsable;
    }
    
    public ArrayList<Sospechoso> getListaSospechosos() {
        return listaSospechosos;
    }
    
    // Método toString
    @Override
    public String toString() {
        return "\n=== CASO #" + numeroCaso + " - " + nombreCaso + " ===" +
               "\nDetective a cargo: " + detectiveResponsable.getNombre() +
               "\nNúmero de sospechosos: " + listaSospechosos.size();
    }
}