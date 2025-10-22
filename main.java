public class Main {
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════╗");
        System.out.println("║  OFICINA DE DETECTIVES 'EL DESTAPE'       ║");
        System.out.println("╚═══════════════════════════════════════════╝\n");
        
        // Crear un detective
        Detective scobaDu = new Detective("Scoba Du", 5);
        System.out.println("Detective creado: " + scobaDu + "\n");
        
        // Crear un caso
        Caso caso8767 = new Caso(8767, "Nube Azul", scobaDu);
        System.out.println(caso8767);
        System.out.println("\nDescripción: Sospecha de falsificación de firma en un cheque.\n");
        
        // Crear sospechosos
        Sospechoso sospechoso1 = new Sospechoso(
            "Juan Pérez", 
            "El Cheque", 
            35, 
            "Calle 45 #23-67", 
            "foto1.jpg", 
            "Altura media, cabello negro, complexión delgada"
        );
        
        Sospechoso sospechoso2 = new Sospechoso(
            "María González", 
            "La Firma", 
            28, 
            "Avenida 19 #12-34", 
            "foto2.jpg", 
            "Altura baja, cabello castaño, usa gafas"
        );
        
        Sospechoso sospechoso3 = new Sospechoso(
            "Carlos Ramírez", 
            "", 
            42, 
            "Carrera 7 #89-01", 
            "foto3.jpg", 
            "Altura alta, cabello cano, complexión robusta"
        );
        
        // Agregar sospechosos al caso
        System.out.println("\n--- Agregando Sospechosos ---");
        caso8767.agregarSospechoso(sospechoso1);
        caso8767.agregarSospechoso(sospechoso2);
        caso8767.agregarSospechoso(sospechoso3);
        
        // Verificar duplicados antes de agregar
        System.out.println("\n--- Verificando Duplicados ---");
        Sospechoso duplicado = new Sospechoso(
            "Juan Pérez", 
            "Otro Alias", 
            35, 
            "Otra Dirección", 
            "foto4.jpg", 
            "Misma persona"
        );
        
        if (caso8767.sospechosoDuplicado(duplicado)) {
            System.out.println("❌ ALERTA: El sospechoso " + duplicado.getNombre() + 
                             " ya está registrado en este caso.");
        } else {
            caso8767.agregarSospechoso(duplicado);
        }
        
        // Buscar un sospechoso por nombre
        System.out.println("\n--- Buscando Sospechoso ---");
        String nombreBuscado = "María González";
        Sospechoso encontrado = caso8767.buscarSospechosoPorNombre(nombreBuscado);
        
        if (encontrado != null) {
            System.out.println("✓ Sospechoso encontrado:");
            System.out.println(encontrado);
        } else {
            System.out.println("✗ Sospechoso '" + nombreBuscado + "' no encontrado en el sistema.");
        }
        
        // Buscar un sospechoso que no existe
        nombreBuscado = "Pedro López";
        encontrado = caso8767.buscarSospechosoPorNombre(nombreBuscado);
        
        if (encontrado != null) {
            System.out.println("✓ Sospechoso encontrado:");
            System.out.println(encontrado);
        } else {
            System.out.println("✗ Sospechoso '" + nombreBuscado + "' no encontrado en el sistema.");
        }
        
        // Mostrar todos los sospechosos del caso
        caso8767.mostrarSospechosos();
        
        // Resumen final
        System.out.println("\n" + caso8767);
        System.out.println("\n╔═══════════════════════════════════════════╗");
        System.out.println("║     Investigación en progreso...          ║");
        System.out.println("╚═══════════════════════════════════════════╝");
    }
}

