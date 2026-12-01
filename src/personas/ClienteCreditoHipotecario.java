/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personas;

/**
 *
 * @author Carles
 */
public class ClienteCreditoHipotecario extends Cliente {
    private double porcentajeInicialMinimo;

    public ClienteCreditoHipotecario(double porcentajeInicialMinimo, String dni, String nombres, String apellidos, String estadoCivil, String telefono, String correo, double ingresoMensualFamiliar, Conyugue conyugue) {
        super(dni, nombres, apellidos, estadoCivil, telefono, correo, ingresoMensualFamiliar, conyugue);
        this.porcentajeInicialMinimo = porcentajeInicialMinimo;
    }

    @Override
    public String getModalidad() {
        return "credito hipotecario";
    }

    @Override
    public double calcularPrecioFinal(double precioUnidadInmobiliaria) {
        return precioUnidadInmobiliaria;
    }

    @Override
    public double cuotaInicialMinima(double precioFinal) {
        return precioFinal * porcentajeInicialMinimo;
    }

    public double getPorcentajeInicialMinimo() {
        return porcentajeInicialMinimo;
    }
}
