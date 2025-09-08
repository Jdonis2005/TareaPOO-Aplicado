import java.time.LocalDateTime;

// Enum para EstadoCita
enum EstadoCita {
    PROGRAMADA,
    CONFIRMADA,
    ATENDIDA,
    CANCELADA
}

// Clase Dueno
class Dueno {
    private long id;
    private String nombreCompleto;
    private String telefono;
    private String email;
    private String direccion;

    // Constructor completo
    public Dueno(long id, String nombreCompleto, String telefono, String email, String direccion) {
        setId(id);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
        setEmail(email);
        setDireccion(direccion);
    }

    // Constructor sobrecargado
    public Dueno(long id, String nombreCompleto, String telefono) {
        this(id, nombreCompleto, telefono, null, "sin dirección");
    }

    // Getters y setters con validaciones
    public long getId() { return id; }
    public void setId(long id) {
        if (id <= 0) throw new IllegalArgumentException("ID debe ser positivo");
        this.id = id;
    }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("Nombre completo no puede ser nulo o vacío");
        }
        this.nombreCompleto = nombreCompleto.trim();
    }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            throw new IllegalArgumentException("Teléfono no puede ser nulo o vacío");
        }
        this.telefono = telefono.trim();
    }

    public String getEmail() { return email; }
    public void setEmail(String email) {
        this.email = email; // Email puede ser null
    }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) {
        if (direccion == null) {
            throw new IllegalArgumentException("Dirección no puede ser nula");
        }
        this.direccion = direccion;
    }

    public String resumen() {
        return String.format("Dueño #%d: %s - Tel: %s", id, nombreCompleto, telefono);
    }
}

// Clase Paciente
class Paciente {
    private long id;
    private String nombre;
    private String especie;
    private String raza;
    private int edadMeses;
    private double pesoKg;

    // Constructor completo
    public Paciente(long id, String nombre, String especie, String raza, int edadMeses, double pesoKg) {
        setId(id);
        setNombre(nombre);
        setEspecie(especie);
        setRaza(raza);
        setEdadMeses(edadMeses);
        setPesoKg(pesoKg);
    }

    // Constructor sobrecargado
    public Paciente(long id, String nombre, String especie) {
        this(id, nombre, especie, "mestizo", 1, 1.0);
    }

    // Getters y setters con validaciones
    public long getId() { return id; }
    public void setId(long id) {
        if (id <= 0) throw new IllegalArgumentException("ID debe ser positivo");
        this.id = id;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Nombre no puede ser nulo o vacío");
        }
        this.nombre = nombre.trim();
    }

    public String getEspecie() { return especie; }
    public void setEspecie(String especie) {
        if (especie == null || especie.trim().isEmpty()) {
            throw new IllegalArgumentException("Especie no puede ser nula o vacía");
        }
        this.especie = especie.trim().toLowerCase();
    }

    public String getRaza() { return raza; }
    public void setRaza(String raza) {
        if (raza == null) throw new IllegalArgumentException("Raza no puede ser nula");
        this.raza = raza;
    }

    public int getEdadMeses() { return edadMeses; }
    public void setEdadMeses(int edadMeses) {
        if (edadMeses <= 0) throw new IllegalArgumentException("Edad debe ser positiva");
        this.edadMeses = edadMeses;
    }

    public double getPesoKg() { return pesoKg; }
    public void setPesoKg(double pesoKg) {
        if (pesoKg <= 0) throw new IllegalArgumentException("Peso debe ser positivo");
        this.pesoKg = pesoKg;
    }

    public boolean esCachorro() {
        return edadMeses <= 18; // Consideramos cachorro si tiene 18 meses o menos
    }

    public String resumen() {
        return String.format("Paciente #%d: %s (%s) - %d meses - %.1f kg",
                id, nombre, especie, edadMeses, pesoKg);
    }
}

// Clase Cita
class Cita {
    private long id;
    private LocalDateTime fechaHora;
    private Dueno dueno;
    private Paciente paciente;
    private EstadoCita estado;
    private String motivoCancelacion;

    public Cita(long id, LocalDateTime fechaHora, Dueno dueno, Paciente paciente) {
        setId(id);
        setFechaHora(fechaHora);
        setDueno(dueno);
        setPaciente(paciente);
        this.estado = EstadoCita.PROGRAMADA;
        this.motivoCancelacion = null;
    }

    // Getters y setters
    public long getId() { return id; }
    public void setId(long id) {
        if (id <= 0) throw new IllegalArgumentException("ID debe ser positivo");
        this.id = id;
    }

    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) {
        if (fechaHora == null || fechaHora.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Fecha debe ser futura");
        }
        this.fechaHora = fechaHora;
    }

    public Dueno getDueno() { return dueno; }
    public void setDueno(Dueno dueno) {
        if (dueno == null) throw new IllegalArgumentException("Dueño no puede ser nulo");
        this.dueno = dueno;
    }

    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) {
        if (paciente == null) throw new IllegalArgumentException("Paciente no puede ser nulo");
        this.paciente = paciente;
    }

    public EstadoCita getEstado() { return estado; }

    public String getMotivoCancelacion() { return motivoCancelacion; }

    // Métodos de estado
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
}