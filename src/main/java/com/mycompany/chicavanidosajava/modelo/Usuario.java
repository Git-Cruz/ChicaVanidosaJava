
package com.mycompany.chicavanidosajava.modelo;

public class Usuario {

    private int idUsuario;
    private String usuario;
    private String contrasenaHash;
    private String rol;
    private Integer clienteId;
    private boolean activo;

    // Constructor vacío
    public Usuario() {
    }

    // Constructor completo
    public Usuario(int idUsuario, String usuario,
                   String contrasenaHash, String rol,
                   Integer clienteId, boolean activo) {

        this.idUsuario = idUsuario;
        this.usuario = usuario;
        this.contrasenaHash = contrasenaHash;
        this.rol = rol;
        this.clienteId = clienteId;
        this.activo = activo;
    }

    // Getters y Setters

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasenaHash() {
        return contrasenaHash;
    }

    public void setContrasenaHash(String contrasenaHash) {
        this.contrasenaHash = contrasenaHash;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public Integer getClienteId() {
        return clienteId;
    }

    public void setClienteId(Integer clienteId) {
        this.clienteId = clienteId;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
