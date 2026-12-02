package ventas;

/**
 *
 * @author Luciano
 */
public class Paquete implements ItemVendible {
    private String codigo;
    private String nombre;
    private double precioPromocional;
    private Adicional[] adicionales;
    private int cantidadAdicionales;

    public Paquete(String codigo, String nombre, double precioPromocional) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioPromocional = precioPromocional;
        this.adicionales = new Adicional[10];
        this.cantidadAdicionales = 0;
    }

    public boolean agregarAdicional(Adicional a) {
        if (cantidadAdicionales < adicionales.length) {
            adicionales[cantidadAdicionales] = a;
            cantidadAdicionales++;
            return true;
        }
        return false;
    }

    public void agregarAdicional(Adicional[] lista) {
        for (int i = 0; i < lista.length; i++) {
            agregarAdicional(lista[i]);
        }
    }

    public void quitarAdicionales() {
        adicionales = new Adicional[10];
        cantidadAdicionales = 0;
    }

    @Override
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    @Override
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    @Override
    public double getPrecio() {
        return precioPromocional;
    }
    public void setPrecioPromocional(double precioPromocional) { this.precioPromocional = precioPromocional; }

    public Adicional getAdicional(int i) { return adicionales[i]; }
    public int getCantidadAdicionales() { return cantidadAdicionales; }

    public double precioSinPromocion() {
        double suma = 0;
        for (int i = 0; i < cantidadAdicionales; i++) {
            suma += adicionales[i].getPrecio();
        }
        return suma;
    }

    @Override
    public boolean hayStock() {
        for (int i = 0; i < cantidadAdicionales; i++) {
            if (!adicionales[i].hayStock()) {
                return false;
            }
        }
        return cantidadAdicionales > 0;
    }

    @Override
    public void descontarStock() {
        for (int i = 0; i < cantidadAdicionales; i++) {
            adicionales[i].descontarStock();
        }
    }

    public String listaAdicionales() {
        String texto = "";
        for (int i = 0; i < cantidadAdicionales; i++) {
            texto += adicionales[i].getNombre();
            if (i < cantidadAdicionales - 1) {
                texto += ", ";
            }
        }
        return texto;
    }

    @Override
    public String toString() {
        return "[PAQUETE] " + codigo + " - " + nombre + " (S/ " + String.format("%.2f", precioPromocional) + ")";
    }
}
