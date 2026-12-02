package ventas;

/**
 *
 * @author Luciano
 */
public class Adicional implements ItemVendible {
    private String codigo;
    private String nombre;
    private double precio;
    private int cantidadDisponible;
    private String codigoProyecto;

    public Adicional(String codigo, String nombre, double precio, int cantidadDisponible, String codigoProyecto) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadDisponible = cantidadDisponible;
        this.codigoProyecto = codigoProyecto;
    }

    @Override
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    @Override
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    @Override
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getCantidadDisponible() { return cantidadDisponible; }
    public void setCantidadDisponible(int cantidadDisponible) { this.cantidadDisponible = cantidadDisponible; }

    public String getCodigoProyecto() { return codigoProyecto; }
    public void setCodigoProyecto(String codigoProyecto) { this.codigoProyecto = codigoProyecto; }

    @Override
    public boolean hayStock() {
        return cantidadDisponible > 0;
    }

    @Override
    public void descontarStock() {
        if (cantidadDisponible > 0) {
            cantidadDisponible--;
        }
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " (S/ " + String.format("%.2f", precio) + ")";
    }
}
