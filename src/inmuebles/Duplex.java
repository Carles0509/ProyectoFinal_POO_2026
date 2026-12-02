/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inmuebles;

/**
 *
 * @author Carles
 */
public class Duplex extends UnidadesInmobiliarias{
    public Duplex(String codigo, String codigoProyecto, String torre, int piso, double areaTechadaM2, double areaLibreM2, int numDormitorios, String vista, double precioBaseM2, String estado) {
        super(codigo, codigoProyecto, torre, piso, areaTechadaM2, areaLibreM2, numDormitorios, vista, precioBaseM2, estado);
    }

    @Override
    public double calcularPrecio() {
        double valorTotalTerraza = (precioBaseM2*0.5)*areaLibreM2;
        return precioBaseM2*areaTechadaM2+valorTotalTerraza;
    }

    @Override
    public String getTipo() {
        return "duplex";
    }
    
}
