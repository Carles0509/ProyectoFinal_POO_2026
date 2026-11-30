/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personas;

/**
 *
 * @author Carles
 */
public abstract class Cliente {
    protected String dni;
    protected String nombres;
    protected String apellidos;
    protected String estadoCivil;
    protected String telefono;
    protected String correo;
    protected double ingresoMensualFamiliar;
    protected Conyugue conyugue;

    public Cliente(String dni, String nombres, String apellidos, String estadoCivil, String telefono, String correo, double ingresoMensualFamiliar, Conyugue conyugue) {
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.estadoCivil = estadoCivil;
        this.telefono = telefono;
        this.correo = correo;
        this.ingresoMensualFamiliar = ingresoMensualFamiliar;
        this.conyugue = conyugue;
    }
    
    public abstract String getModalidad();
    public abstract double calcularPrecioFinal(double precioUnidadInmobiliaria);
    public abstract double cuotaInicialMinima(double precioFinal);
}
