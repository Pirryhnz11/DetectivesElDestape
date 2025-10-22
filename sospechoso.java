public class Sospechoso {
    // Propiedades
    private String nombre;
    private String alias;
    private int edad;
    private String direccion;
    private String foto;
    private String descripcionFisica;
    
    // Constructor
    public Sospechoso(String nombre, String alias, int edad, String direccion, 
                      String foto, String descripcionFisica) {
        this.nombre = nombre;
        this.alias = alias;
        this.edad = edad;
        this.direccion = direccion;
        this.foto = foto;
        this.descripcionFisica = descripcionFisica;
    }
    
    // Getters y Setters
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getAlias() {
        return alias;
    }
    
    public void setAlias(String alias) {
        this.alias = alias;
    }
    
    public int getEdad() {
        return edad;
    }
    
    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    public String getDireccion() {
        return direccion;
    }
    
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    public String getFoto() {
        return foto;
    }
    
    public void setFoto(String foto) {
        this.foto = foto;
    }
    
    public String getDescripcionFisica() {
        return descripcionFisica;
    }
    
    public void setDescripcionFisica(String descripcionFisica) {
        this.descripcionFisica = descripcionFisica;
    }
    
    // Método toString para mostrar la información del sospechoso
    @Override
    public String toString() {
        return "Sospechoso: " + nombre + 
               (alias != null && !alias.isEmpty() ? " (Alias: " + alias + ")" : "") +
               "\nEdad: " + edad + " años" +
               "\nDirección: " + direccion +
               "\nDescripción física: " + descripcionFisica +
               "\n";
    }
}   