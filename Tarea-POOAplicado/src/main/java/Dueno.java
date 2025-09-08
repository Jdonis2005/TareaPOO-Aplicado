import java.util.Random;

class Dueno {
    private long id;
    private String nombreCompleto;
    private String telefono;
    private String email;
    private String direccion;

    // Constructor completo
    public Dueno(long id, String nombreCompleto, String telefono, String email, String direccion) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
    }

    // Constructor sobrecargado
    public Dueno(long id, String nombreCompleto, String telefono) {
        this(id, nombreCompleto, telefono, null, "sin dirección");
    }

    public String resumen() {
        return String.format("Dueño #%d: %s - Tel: %s", id, nombreCompleto, telefono);
    }

    // Getters
    public long getId() { return id; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getTelefono() { return telefono; }
}

class Paciente {
    private long id;
    private String nombre;
    private String especie;
    private String raza;
    private int edadMeses;
    private double pesoKg;

    // Constructor completo
    public Paciente(long id, String nombre, String especie, String raza, int edadMeses, double pesoKg) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edadMeses = edadMeses;
        this.pesoKg = pesoKg;
    }

    // Constructor sobrecargado
    public Paciente(long id, String nombre, String especie) {
        this(id, nombre, especie, "mestizo", 1, 1.0);
    }

    public String resumen() {
        return String.format("Paciente #%d: %s (%s) - %d meses - %.1f kg",
                id, nombre, especie, edadMeses, pesoKg);
    }

    // Getters
    public long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEspecie() { return especie; }
    public String getRaza() { return raza; }
    public int getEdadMeses() { return edadMeses; }
    public double getPesoKg() { return pesoKg; }
}

public class Main {
    public static void main(String[] args) {
        // Parte B: Generación masiva de datos
        System.out.println("=== GENERACIÓN MASIVA DE DATOS ===");

        // Crear arreglos
        Dueno[] duenos = new Dueno[500];
        Paciente[] pacientes = new Paciente[1000];
        Random random = new Random(42); // Semilla fija para resultados consistentes

        // 1. Crear 500 dueños
        for (int i = 0; i < 500; i++) {
            long id = i + 1;
            String nombre = "Dueño " + (i + 1);

            // Generar teléfono aleatorio de 8 dígitos
            String telefono = "502-" + String.format("%08d", random.nextInt(100000000));

            // Crear dueño con constructor sobrecargado
            duenos[i] = new Dueno(id, nombre, telefono);
        }

        // 2. Crear 1000 pacientes (2 por dueño)
        for (int i = 0; i < 1000; i++) {
            long id = i + 1;
            String nombre = "Mascota " + (i + 1);

            // Especie alterna por índice
            String especie = (i % 2 == 0) ? "perro" : "gato";

            // Edad en meses (1 a 120)
            int edadMeses = (i % 120) + 1;

            // Peso en kg (1.0 a 30.0)
            double pesoKg = 1.0 + (i % 30);

            // Raza por defecto
            String raza = "mestizo";

            // Crear paciente con constructor completo
            pacientes[i] = new Paciente(id, nombre, especie, raza, edadMeses, pesoKg);
        }

        // 3. Verificación: primeros 3 dueños
        System.out.println("\n=== PRIMEROS 3 DUEÑOS ===");
        for (int i = 0; i < 3; i++) {
            System.out.println(duenos[i].resumen());
        }

        // 4. Verificación: primeras 6 mascotas
        System.out.println("\n=== PRIMERAS 6 MASCOTAS ===");
        for (int i = 0; i < 6; i++) {
            System.out.println(pacientes[i].resumen());
        }

        // 5. Verificación adicional: mostrar que hay 2 mascotas por dueño
        System.out.println("\n=== VERIFICACIÓN 2 MASCOTAS POR DUEÑO ===");
        System.out.println("Total dueños: " + duenos.length);
        System.out.println("Total mascotas: " + pacientes.length);
        System.out.println("Mascotas por dueño: " + (pacientes.length / duenos.length));

        // 6. Mostrar algunas mascotas de dueños específicos
        System.out.println("\n=== EJEMPLO MASCOTAS DEL DUEÑO 1 ===");
        for (int i = 0; i < 1000; i++) {
            if (pacientes[i].getId() == 1 || pacientes[i].getId() == 2) {
                System.out.println(pacientes[i].resumen());
            }
        }
    }
}