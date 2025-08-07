package mx.edu.utez.logica;

public class tablita {
    private String codigoBien;
    private String descripcion;
    private String marca;
    private String modelo;
    private String numSerie;
    private String estado;

    public tablita(String codigoBien, String descripcion, String marca, String modelo, String numSerie, String estado) {
        this.codigoBien = codigoBien;
        this.descripcion = descripcion;
        this.marca = marca;
        this.modelo = modelo;
        this.numSerie = numSerie;
        this.estado = estado;
    }

    public String getCodigoBien() {
        return codigoBien;
    }

    public void setCodigoBien(String codigoBien) {
        this.codigoBien = codigoBien;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getNumSerie() {
        return numSerie;
    }

    public void setNumSerie(String numSerie) {
        this.numSerie = numSerie;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}