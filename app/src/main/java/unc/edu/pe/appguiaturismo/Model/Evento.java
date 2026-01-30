package unc.edu.pe.appguiaturismo.Model;

public class Evento {
    private String titulo;
    private String lugar;
    private String hora;
    private String dia;
    private String mes;

    public Evento(String titulo, String lugar, String hora, String dia, String mes) {
        this.titulo = titulo;
        this.lugar = lugar;
        this.hora = hora;
        this.dia = dia;
        this.mes = mes;
    }

    public String getTitulo() { return titulo; }
    public String getLugar() { return lugar; }
    public String getHora() { return hora; }
    public String getDia() { return dia; }
    public String getMes() { return mes; }
}