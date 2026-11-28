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
    protected double ingresoMensual;
    protected Conyugue conyugue;
    
    public abstract String getModalidad();
    public abstract double calcularPrecioFinal();
    public abstract double cuotaInicialMinima();
}
