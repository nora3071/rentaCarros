package com.rentaCarros.modelos;

public class Alquiler {
    private int id;
    private Cliente cliente;
    private Carro carro;
    private int dias;

    public Alquiler() {
    }

    public Alquiler(int id, Cliente cliente, Carro carro, int dias) {
        this.id = id;
        this.cliente = cliente;
        this.carro = carro;
        this.dias = dias;
    }

    public double calcularCosto() {
        if (dias <= 0 || dias > 30) {
            System.out.println(" Días inválidos (máximo 30).");
            return 0;
        }

        double costo = dias * carro.getPrecioPorDia();

        costo += 300; // seguro obligatorio

        return costo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Carro getCarro() {
        return carro;
    }

    public void setCarro(Carro carro) {
        this.carro = carro;
    }

    public int getDias() {
        return dias;
    }

    public void setDias(int dias) {
        this.dias = dias;
    }

    @Override
    public String toString() {
        return "Alquiler{" +
                "id=" + id +
                ", cliente=" + cliente +
                ", carro=" + carro +
                ", dias=" + dias +
                '}';
    }
}
