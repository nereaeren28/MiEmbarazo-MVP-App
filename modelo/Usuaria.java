package modelo;

public class Usuaria {
    private int id;
    private String nombre;
    private String email;
    private int semanasGestacion;

    public Usuaria(int id, String nombre, String email, int semanasGestacion) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.semanasGestacion = semanasGestacion;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getSemanasGestacion() { return semanasGestacion; }
    public void setSemanasGestacion(int semanasGestacion) { this.semanasGestacion = semanasGestacion; }
}