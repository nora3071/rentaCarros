package com.rentaCarros.modelos;

public class Cliente {
    private String nombre;
    private String cedula;
    private boolean licencia;
    private int edad;
    private String telefono;

    public Cliente() {
    }

    public Cliente(String nombre, String cedula, boolean licencia, int edad, String telefono) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.licencia = licencia;
        this.edad = edad;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public boolean isLicencia() {
        return licencia;
    }

    public void setLicencia(boolean licencia) {
        this.licencia = licencia;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;

    }
    private boolean telefonoValido() {
        return telefono.length() == 8;
    }
    public boolean esValidoParaAlquilar() {
        return licencia && edad >= 21 && edad <= 80 && telefonoValido();
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nombre='" + nombre + '\'' +
                ", cedula='" + cedula + '\'' +
                ", licencia=" + licencia +
                ", edad=" + edad +
                ", telefono='" + telefono + '\'' +
                '}';
    }
}
