public class Detective {
    // Propiedades
    private String nombre;
    private int aniosExperiencia;
    
    // Constructor
    public Detective(String nombre, int aniosExperiencia) {
        this.nombre = nombre;
        this.aniosExperiencia = aniosExperiencia;
    }
    
    // Getters y Setters
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public int getAniosExperiencia() {
        return aniosExperiencia;
    }
    
    public void setAniosExperiencia(int aniosExperiencia) {
        this.aniosExperiencia = aniosExperiencia;
    }
    
    // Método toString
    @Override
    public String toString() {
        return "Detective: " + nombre + " (Experiencia: " + aniosExperiencia + " años)";
    }
}
