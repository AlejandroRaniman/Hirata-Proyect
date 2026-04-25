package model;

public class Camiones {
    // Atributos (coinciden con tu tabla 'camiones' en SQL)
    private int id;
    private String patente;
    private String marca;
    private String modelo;
    private int km;
    private String fechaUltimaMantencion;
    private String estado;

    // Constructor vacío (necesario para algunas librerías)
    public Camiones() {
    }

    // Constructor con parámetros para crear un camión nuevo
    public Camiones(String patente, String marca, String modelo, int km, String fechaUltimaMantencion, String estado) {
        this.patente = patente;
        this.marca = marca;
        this.modelo = modelo;
        this.km = km;
        this.fechaUltimaMantencion = fechaUltimaMantencion;
        this.estado = estado;
    }

    // Getters y Setters (NetBeans los genera solos con Alt + Insert)
    public String getPatente() { return patente; }
    public void setPatente(String patente) { this.patente = patente; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getKm() { return km; }
    public void setKm(int km) { this.km = km; }

    public String getFechaUltimaMantencion() { return fechaUltimaMantencion; }
    public void setFechaUltimaMantencion(String fechaUltimaMantencion) { this.fechaUltimaMantencion = fechaUltimaMantencion; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}