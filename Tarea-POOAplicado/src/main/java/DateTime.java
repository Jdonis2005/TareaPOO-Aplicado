import java.time.LocalDateTime;
import java.util.Random;

enum EstadoCita {
    PROGRAMADA,
    CONFIRMADA,
    ATENDIDA,
    CANCELADA
}

class Dueno {
    private long id;
    private String nombreCompleto;
    private String telefono;
    private String email;
    private String direccion;

    public Dueno(long id, String nombreCompleto, String telefono, String email, String direccion) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
    }

    public Dueno(long id, String nombreCompleto, String telefono) {
        this(id, nombreCompleto, telefono, null, "sin dirección");
    }

    public String resumen() {
        return String.format("Dueño #%d: %s - Tel: %s", id, nombreCompleto, telefono);
    }

    public long getId() { return id; }
    public String getNombreCompleto() { return nombreCompleto; }
}

class Paciente {
    private long id;
    private String nombre;
    private String especie;
    private String raza;
    private int edadMeses;
    private double pesoKg;

    public Paciente(long id, String nombre, String especie, String raza, int edadMeses, double pesoKg) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edadMeses = edadMeses;
        this.pesoKg = pesoKg;
    }

    public Paciente(long id, String nombre, String especie) {
        this(id, nombre, especie, "mestizo", 1, 1.0);
    }

    public boolean esCachorro() {
        return edadMeses <= 18;
    }

    public String resumen() {
        return String.format("Paciente #%d: %s (%s) - %d meses - %.1f kg",
                id, nombre, especie, edadMeses, pesoKg);
    }

    public long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEspecie() { return especie; }
    public int getEdadMeses() { return edadMeses; }
    public double getPesoKg() { return pesoKg; }
}

class Cita {
    private long id;
    private LocalDateTime fechaHora;
    private Dueno dueno;
    private Paciente paciente;
    private EstadoCita estado;
    private String motivoCancelacion;

    public Cita(long id, LocalDateTime fechaHora, Dueno dueno, Paciente paciente) {
        this.id = id;
        setFechaHora(fechaHora);
        this.dueno = dueno;
        this.paciente = paciente;
        this.estado = EstadoCita.PROGRAMADA;
        this.motivoCancelacion = null;
    }

    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) {
        if (fechaHora == null || fechaHora.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("La fecha debe ser futura");
        }
        this.fechaHora = fechaHora;
    }

    public EstadoCita getEstado() { return estado; }
    public String getMotivoCancelacion() { return motivoCancelacion; }

    public void reagendar(LocalDateTime nuevaFecha) {
        if (estado != EstadoCita.PROGRAMADA && estado != EstadoCita.CONFIRMADA) {
            throw new IllegalStateException("No se puede reagendar una cita " + estado);
        }
        setFechaHora(nuevaFecha);
        this.estado = EstadoCita.PROGRAMADA;
    }

    public void cancelar(String motivo) {
        if (estado == EstadoCita.ATENDIDA) {
            throw new IllegalStateException("No se puede cancelar una cita ya atendida");
        }
        this.estado = EstadoCita.CANCELADA;
        this.motivoCancelacion = motivo;
    }

    public void marcarAtendida() {
        if (estado == EstadoCita.CANCELADA) {
            throw new IllegalStateException("No se puede marcar como atendida una cita cancelada");
        }
        this.estado = EstadoCita.ATENDIDA;
    }

    public String resumen() {
        return String.format("Cita #%d: %s - %s - %s",
                id, fechaHora.toString(), dueno.getNombreCompleto(), paciente.getNombre());
    }

    public long getId() { return id; }
}

public class Main {
    public static void main(String[] args) {
        // Generar datos (Parte B)
        Dueno[] duenos = new Dueno[500];
        Paciente[] pacientes = new Paciente[1000];
        Random random = new Random(42);

        for (int i = 0; i < 500; i++) {
            long id = i + 1;
            String nombre = "Dueño " + (i + 1);
            String telefono = "502-" + String.format("%08d", random.nextInt(100000000));
            duenos[i] = new Dueno(id, nombre, telefono);
        }

        for (int i = 0; i < 1000; i++) {
            long id = i + 1;
            String nombre = "Mascota " + (i + 1);
            String especie = (i % 2 == 0) ? "perro" : "gato";
            int edadMeses = (i % 120) + 1;
            double pesoKg = 1.0 + (i % 30);
            String raza = "mestizo";
            pacientes[i] = new Paciente(id, nombre, especie, raza, edadMeses, pesoKg);
        }

        // Parte D: Citas
        System.out.println("=== SISTEMA DE CITAS ===");

        // 1. Crear 40 citas para los primeros 20 dueños (2 por dueño)
        Cita[] citas = new Cita[40];
        LocalDateTime ahora = LocalDateTime.now();

        for (int i = 0; i < 40; i++) {
            long id = i + 1;

            // Asignar dueño: primeros 20 dueños (2 citas por dueño)
            Dueno dueno = duenos[i / 2]; // i=0,1 -> dueño0; i=2,3 -> dueño1; etc.

            // Asignar paciente: usar pacientes pares para evitar duplicados
            Paciente paciente = pacientes[i * 2];

            // Crear fecha futura: hoy + 1 día + i horas
            LocalDateTime fechaHora = ahora.plusDays(1).plusHours(i);

            citas[i] = new Cita(id, fechaHora, dueno, paciente);
        }

        // 2. Aplicar acciones por condiciones
        System.out.println("\n=== APLICANDO ACCIONES A CITAS ===");

        for (int i = 0; i < citas.length; i++) {
            Cita cita = citas[i];

            try {
                if (cita.getId() % 2 == 0) {
                    // ID par: reagendar +1 día
                    System.out.println("Reagendando cita #" + cita.getId());
                    cita.reagendar(cita.getFechaHora().plusDays(1));
                } else if (cita.getId() % 3 == 0) {
                    // ID múltiplo de 3: cancelar
                    System.out.println("Cancelando cita #" + cita.getId());
                    cita.cancelar("no puede asistir");
                } else {
                    // Restantes: marcar como atendida
                    System.out.println("Marcando como atendida cita #" + cita.getId());
                    cita.marcarAtendida();
                }
            } catch (Exception e) {
                System.out.println("Error procesando cita #" + cita.getId() + ": " + e.getMessage());
            }
        }

        // 3. Resumen final de todas las citas
        System.out.println("\n=== RESUMEN FINAL DE CITAS ===");
        System.out.println("Total de citas creadas: " + citas.length);

        // Contadores por estado
        int programadas = 0, atendidas = 0, canceladas = 0;

        for (int i = 0; i < citas.length; i++) {
            Cita cita = citas[i];
            String estadoInfo = cita.getEstado().toString();

            if (cita.getMotivoCancelacion() != null) {
                estadoInfo += " (" + cita.getMotivoCancelacion() + ")";
            }

            System.out.println(cita.resumen() + " - " + estadoInfo);

            // Contar por estado
            switch (cita.getEstado()) {
                case PROGRAMADA: programadas++; break;
                case ATENDIDA: atendidas++; break;
                case CANCELADA: canceladas++; break;
            }
        }

        // 4. Estadísticas finales
        System.out.println("\n=== ESTADÍSTICAS DE CITAS ===");
        System.out.println("Citas programadas: " + programadas);
        System.out.println("Citas atendidas: " + atendidas);
        System.out.println("Citas canceladas: " + canceladas);

        // Verificación de la distribución 2 citas por dueño
        System.out.println("\n=== VERIFICACIÓN 2 CITAS POR DUEÑO ===");
        for (int i = 0; i < 5; i++) { // Mostrar primeros 5 dueños
            int citasCount = 0;
            System.out.println("Dueño " + (i + 1) + " tiene citas:");

            for (Cita cita : citas) {
                if (cita.getDueno().getId() == i + 1) {
                    citasCount++;
                    System.out.println("   - " + cita.resumen());
                }
            }

            System.out.println("   Total: " + citasCount + " citas\n");
        }
    }
}