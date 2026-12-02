package principal;

import gestores.Sistema;
import gui.VentanaLogin;

/**
 *
 * @author Luciano
 */
public class Main {
    public static void main(String[] args) {
        Sistema sistema = new Sistema();
        sistema.cargarDatosPrueba();
        new VentanaLogin(sistema).setVisible(true);
    }
}
