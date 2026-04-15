package com.rentaCarros.modelos;

public class Carro {
    private String marca;
    private String modelo;
    private double precioPorDia;
    private boolean disponible;

    public Carro() {
        this.disponible = true;
    }

    public Carro(String marca, String modelo, double precioPorDia) {
        this.marca = marca;
        this.modelo = modelo;
        this.precioPorDia = precioPorDia;
        this.disponible = true;
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public double getPrecioPorDia() { return precioPorDia; }
    public void setPrecioPorDia(double precioPorDia) { this.precioPorDia = precioPorDia; }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public void alquilar() {
        if (disponible) {
            disponible = false;
        }
    }

    public void devolver() {
        disponible = true;
    }

    @Override
    public String toString() {
        // Aquí mantengo el formato original de tu clase sumando el estado de disponibilidad
        return "Carro{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", precioPorDia=" + precioPorDia +
                ", disponible=" + (disponible ? "Si" : "No (Alquilado)") +
                '}';
    }
}
