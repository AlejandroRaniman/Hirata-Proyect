package model;

public class Usuario {

    private int id;
    private String nombre;
    private String usuario;
    private String rut;
    private String telefono;
    private String email;
    private String contrasena;

    // Constructor vacío (OBLIGATORIO)
    public Usuario() {
    }

    // Constructor con datos (opcional)
    public Usuario(String nombre, String usuario, String rut,
                   String telefono, String email, String contrasena) {
        this.nombre = nombre;
        this.usuario = usuario;
        this.rut = rut;
        this.telefono = telefono;
        this.email = email;
        this.contrasena = contrasena;
    }

    // GETTERS Y SETTERS
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}