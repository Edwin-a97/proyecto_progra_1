package com.enlatadosmg.model;

import com.enlatadosmg.structures.list.ListaEnlazada;
import com.enlatadosmg.structures.list.Nodo;

import java.time.LocalDateTime;

public class Pedido {

    private int id;
    private String departamentoOrigen;
    private String departamentoDestino;
    private LocalDateTime fechaHoraInicio;

    private Cliente cliente;          // apuntador lógico a AVL de clientes
    private Repartidor repartidor;    // apuntador lógico a cola de repartidores
    private Vehiculo vehiculo;        // apuntador lógico a cola de vehículos
    private ListaEnlazada<Caja> cajas; // apuntador lógico a lista enlazada de cajas

    private int numeroCajas;
    private String estado; // Pendiente o Completado

    public Pedido() {
    }

    public Pedido(int id,
                  String departamentoOrigen,
                  String departamentoDestino,
                  Cliente cliente,
                  Repartidor repartidor,
                  Vehiculo vehiculo,
                  ListaEnlazada<Caja> cajas) {

        this.id = id;
        this.departamentoOrigen = departamentoOrigen;
        this.departamentoDestino = departamentoDestino;
        this.fechaHoraInicio = LocalDateTime.now();
        this.cliente = cliente;
        this.repartidor = repartidor;
        this.vehiculo = vehiculo;
        this.cajas = cajas;
        this.numeroCajas = contarCajas(cajas);
        this.estado = "Pendiente";
    }

    private int contarCajas(ListaEnlazada<Caja> lista) {
        int count = 0;
        Nodo<Caja> temp = lista.getHead();
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    public void completar() {
        this.estado = "Completado";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDepartamentoOrigen() {
        return departamentoOrigen;
    }

    public void setDepartamentoOrigen(String departamentoOrigen) {
        this.departamentoOrigen = departamentoOrigen;
    }

    public String getDepartamentoDestino() {
        return departamentoDestino;
    }

    public void setDepartamentoDestino(String departamentoDestino) {
        this.departamentoDestino = departamentoDestino;
    }

    public LocalDateTime getFechaHoraInicio() {
        return fechaHoraInicio;
    }

    public void setFechaHoraInicio(LocalDateTime fechaHoraInicio) {
        this.fechaHoraInicio = fechaHoraInicio;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Repartidor getRepartidor() {
        return repartidor;
    }

    public void setRepartidor(Repartidor repartidor) {
        this.repartidor = repartidor;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public ListaEnlazada<Caja> getCajas() {
        return cajas;
    }

    public void setCajas(ListaEnlazada<Caja> cajas) {
        this.cajas = cajas;
        this.numeroCajas = contarCajas(cajas);
    }

    public int getNumeroCajas() {
        return numeroCajas;
    }

    public void setNumeroCajas(int numeroCajas) {
        this.numeroCajas = numeroCajas;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}