/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personas;

/**
 *
 * @author Carles
 */
public class ClienteCreditoMivivienda extends Cliente {
    private double bonoBuenPagador;
    private double valorMaximoVivienda;
    private double porcentajeInicialMinimo;

    public ClienteCreditoMivivienda(double bonoBuenPagador, double valorMaximoVivienda, double porcentajeInicialMinimo, String dni, String nombres, String apellidos, String estadoCivil, String telefono, String correo, double ingresoMensualFamiliar, Conyugue conyugue) {
        super(dni, nombres, apellidos, estadoCivil, telefono, correo, ingresoMensualFamiliar, conyugue);
        this.bonoBuenPagador = bonoBuenPagador;
        this.valorMaximoVivienda = valorMaximoVivienda;
        this.porcentajeInicialMinimo = porcentajeInicialMinimo;
    }

    @Override
    public String getModalidad() {
        return "credito mivivienda";
    }

    public boolean aplicaBono(double precioUnidadInmobiliaria) {
        return precioUnidadInmobiliaria <= valorMaximoVivienda;
    }

    @Override
    public double calcularPrecioFinal(double precioUnidadInmobiliaria) {
        if (aplicaBono(precioUnidadInmobiliaria)) {
            return precioUnidadInmobiliaria - bonoBuenPagador;
        }
        return precioUnidadInmobiliaria;
    }

    @Override
    public double cuotaInicialMinima(double precioFinal) {
        return precioFinal * porcentajeInicialMinimo;
    }

    public double getBonoBuenPagador() {
        return bonoBuenPagador;
    }

    public double getValorMaximoVivienda() {
        return valorMaximoVivienda;
    }
}
