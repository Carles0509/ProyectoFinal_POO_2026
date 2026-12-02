/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inmuebles;

import java.time.LocalDate;

/**
 *
 * @author Carles
 */
public class Proyecto {
    protected String codigo;
    protected String nombreCondominio;
    protected String direccion;
    protected String distrito;
    protected int cantidadTorres;
    protected int cantidadPisos; 
    protected LocalDate fechaEstimada;
    protected LocalDate fechaEntrega;

    public Proyecto(String codigo, String nombreCondominio, String direccion, String distrito, int cantidadTorres, int cantidadPisos, LocalDate fechaEstimada, LocalDate fechaEntrega) {
        this.codigo = codigo;
        this.nombreCondominio = nombreCondominio;
        this.direccion = direccion;
        this.distrito = distrito;
        this.cantidadTorres = cantidadTorres;
        this.cantidadPisos = cantidadPisos;
        this.fechaEstimada = fechaEstimada;
        this.fechaEntrega = fechaEntrega;
    }
    
    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    public String getNombreCondominio() {
        return nombreCondominio;
    }
    public void setNombreCondominio(String nombreCondominio) {
        this.nombreCondominio = nombreCondominio;
    }
    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    public String getDistrito() {
        return distrito;
    }
    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }
    public int getCantidadTorres() {
        return cantidadTorres;
    }
    public void setCantidadTorres(int cantidadTorres) {
        this.cantidadTorres = cantidadTorres;
    }
    public int getCantidadPisos() {
        return cantidadPisos;
    }
    public void setCantidadPisos(int cantidadPisos) {
        this.cantidadPisos = cantidadPisos;
    }
    public LocalDate getFechaEstimada() {
        return fechaEstimada;
    }
    public void setFechaEstimada(LocalDate fechaEstimada) {
        this.fechaEstimada = fechaEstimada;
    }
    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }
    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }
    
    @Override
    public String toString() {
        return codigo + " - " + nombreCondominio;
    }
}
