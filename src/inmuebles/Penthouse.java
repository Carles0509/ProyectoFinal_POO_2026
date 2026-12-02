/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inmuebles;

/**
 *
 * @author Carles
 */
public class Penthouse extends UnidadesInmobiliarias{
    public Penthouse(String codigo, String codigoProyecto, String torre, int piso, double areaTechadaM2, double areaLibreM2, int numDormitorios, String vista, double precioBaseM2, String estado) {
        super(codigo, codigoProyecto, torre, piso, areaTechadaM2, areaLibreM2, numDormitorios, vista, precioBaseM2, estado);
    }

    @Override
    public double calcularPrecio() {
        double precio = precioBaseM2*(areaLibreM2+areaTechadaM2);
        double recargoVista;
        if (vista.equalsIgnoreCase("interior")) {
            recargoVista = 0.05;
        }else {
            recargoVista = 0.10;
        }
        
        double recargoAzotea = 0.05;
        
        return precio + precio*recargoVista + precio*recargoAzotea;
    }

    @Override
    public String getTipo() {
        return "penthouse";
    }
    
}
