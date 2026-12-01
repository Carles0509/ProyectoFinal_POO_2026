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
    
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public String getEstadoCivil() { return estadoCivil; }
    public void setEstadoCivil(String estadoCivil) { this.estadoCivil = estadoCivil; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public double getIngresoMensualFamiliar() { return ingresoMensualFamiliar; }
    public void setIngresoMensualFamiliar(double ingresoMensualFamiliar) { this.ingresoMensualFamiliar = ingresoMensualFamiliar; }
    public Conyugue getConyugue() { return conyugue; }
    public void setConyugue(Conyugue conyugue) { this.conyugue = conyugue; }

    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }

    @Override
    public String toString() {
        return dni + " - " + getNombreCompleto();
    }
    
    public abstract String getModalidad();
    public abstract double calcularPrecioFinal(double precioUnidadInmobiliaria);
    public abstract double cuotaInicialMinima(double precioFinal);
}
