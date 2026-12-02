package ventas;

/**
 *
 * @author Luciano
 */
public interface ItemVendible {
    String getCodigo();
    String getNombre();
    double getPrecio();
    boolean hayStock();
    void descontarStock();
}
