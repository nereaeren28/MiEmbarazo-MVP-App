package modelo;

public class RegistroDiario {
    private int id;
    private String fecha;
    private int estadoAnimo;
    private String sintomas;
    private int idUsuaria;

    public RegistroDiario(int id, String fecha, int estadoAnimo, String sintomas, int idUsuaria) {
        this.id = id;
        this.fecha = fecha;
        this.estadoAnimo = estadoAnimo;
        this.sintomas = sintomas;
        this.idUsuaria = idUsuaria;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public int getEstadoAnimo() { return estadoAnimo; }
    public void setEstadoAnimo(int estadoAnimo) { this.estadoAnimo = estadoAnimo; }

    public String getSintomas() { return sintomas; }
    public void setSintomas(String sintomas) { this.sintomas = sintomas; }

    public int getIdUsuaria() { return idUsuaria; }
    public void setIdUsuaria(int idUsuaria) { this.idUsuaria = idUsuaria; }
}