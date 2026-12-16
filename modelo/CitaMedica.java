package modelo;

public class CitaMedica {
    private int id;
    private String fecha;
    private String hora;
    private String motivo;
    private int idUsuaria;
    private int idEspecialista;

    public CitaMedica(int id, String fecha, String hora, String motivo, int idUsuaria, int idEspecialista) {
        this.id = id;
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        this.idUsuaria = idUsuaria;
        this.idEspecialista = idEspecialista;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getHora() { return hora; }
    public void setHora(String hora) { this.hora = hora; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public int getIdUsuaria() { return idUsuaria; }
    public void setIdUsuaria(int idUsuaria) { this.idUsuaria = idUsuaria; }

    public int getIdEspecialista() { return idEspecialista; }
    public void setIdEspecialista(int idEspecialista) { this.idEspecialista = idEspecialista; }
}