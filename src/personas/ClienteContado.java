/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personas;

/**
 *
 * @author Carles
 */
public class ClienteContado extends Cliente{
    private double descuento;
    private double porcentajeInicialMinimo;

    public ClienteContado(double descuento, double porcentajeInicialMinimo, String dni, String nombres, String apellidos, String estadoCivil, String telefono, String correo, double ingresoMensualFamiliar, Conyugue conyugue) {
        super(dni, nombres, apellidos, estadoCivil, telefono, correo, ingresoMensualFamiliar, conyugue);
        this.descuento = descuento;
        this.porcentajeInicialMinimo = porcentajeInicialMinimo;
    }

    @Override
    public String getModalidad() {
        return "contado";
    }

    @Override
    public double calcularPrecioFinal(double precioUnidadInmobiliaria) {
        return precioUnidadInmobiliaria - (precioUnidadInmobiliaria*descuento);
    }

    @Override
    public double cuotaInicialMinima(double precioFinal) {
        return precioFinal * porcentajeInicialMinimo;
    }
    
}
