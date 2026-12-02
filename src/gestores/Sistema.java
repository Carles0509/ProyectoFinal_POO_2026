package gestores;

import facturacion.GestorFacturacion;
import inmuebles.Duplex;
import inmuebles.Flat;
import inmuebles.Penthouse;
import inmuebles.Proyecto;
import java.time.LocalDate;
import obra.GestorObra;
import personas.Administrador;
import personas.AsesorInmobiliario;
import personas.ClienteContado;
import personas.ClienteCreditoHipotecario;
import personas.ClienteCreditoMivivienda;
import personas.Conyugue;
import personas.Empleado;
import personas.IngenieroResidente;
import ventas.Adicional;
import ventas.Paquete;

/**
 *
 * @author Luciano
 */
public class Sistema {
    private double descuentoContado;
    private double inicialMinContado;
    private double inicialMinHipotecario;
    private double inicialMinMivivienda;
    private double bonoBuenPagador;
    private double valorMaximoMivivienda;

    private GestorEmpleados empleados;
    private GestorProyectos proyectos;
    private GestorClientes clientes;
    private GestorAdicionales adicionales;
    private GestorVentas ventas;
    private GestorFacturacion facturacion;
    private GestorObra obra;
    private Empleado usuarioActual;
    private boolean datosCargados;

    public Sistema() {
        descuentoContado = 0.05;
        inicialMinContado = 0.20;
        inicialMinHipotecario = 0.10;
        inicialMinMivivienda = 0.075;
        bonoBuenPagador = 25000;
        valorMaximoMivivienda = 488800;
        empleados = new GestorEmpleados();
        proyectos = new GestorProyectos();
        clientes = new GestorClientes();
        adicionales = new GestorAdicionales();
        ventas = new GestorVentas();
        facturacion = new GestorFacturacion();
        obra = new GestorObra();
        usuarioActual = null;
        datosCargados = false;
    }

    public GestorEmpleados getEmpleados() { return empleados; }
    public GestorProyectos getProyectos() { return proyectos; }
    public GestorClientes getClientes() { return clientes; }
    public GestorAdicionales getAdicionales() { return adicionales; }
    public GestorVentas getVentas() { return ventas; }
    public GestorFacturacion getFacturacion() { return facturacion; }
    public GestorObra getObra() { return obra; }
    public Empleado getUsuarioActual() { return usuarioActual; }
    public void setUsuarioActual(Empleado usuarioActual) { this.usuarioActual = usuarioActual; }

    public double getDescuentoContado() { return descuentoContado; }
    public double getInicialMinContado() { return inicialMinContado; }
    public double getInicialMinHipotecario() { return inicialMinHipotecario; }
    public double getInicialMinMivivienda() { return inicialMinMivivienda; }
    public double getBonoBuenPagador() { return bonoBuenPagador; }
    public double getValorMaximoMivivienda() { return valorMaximoMivivienda; }

    public void cargarDatosPrueba() {
        if (datosCargados) return;
        datosCargados = true;

        empleados.agregar(new Administrador("11111111", "Ana", "Torres", "admin", "admin123"));
        empleados.agregar(new AsesorInmobiliario("22222222", "Luis", "Ramos", "asesor", "asesor123"));

        proyectos.agregarProyecto(new Proyecto("P01", "Condominio Los Álamos", "Av. Primavera 123", "Surco", 2, 15, LocalDate.of(2028, 6, 30), null));
        empleados.agregar(new IngenieroResidente("CIP12345", proyectos.buscarProyecto("P01"), "33333333", "Pedro", "Rojas", "ingeniero", "ing123"));

        proyectos.agregarUnidad(new Flat("A-301", "P01", "A", 3, 70, 0, 2, "Interior", 4000, "Disponible"));
        proyectos.agregarUnidad(new Flat("A-801", "P01", "A", 8, 85, 0, 3, "Exterior", 4200, "Disponible"));
        proyectos.agregarUnidad(new Duplex("B-1203", "P01", "B", 12, 110, 25, 3, "Exterior", 4500, "Disponible"));
        proyectos.agregarUnidad(new Penthouse("B-1501", "P01", "B", 15, 150, 60, 4, "Exterior", 5200, "Disponible"));

        clientes.agregar(new ClienteContado(descuentoContado, inicialMinContado,
                "70000001", "Carlos", "Pérez", "Soltero", "987654321", "carlos@mail.com", 25000, null));
        clientes.agregar(new ClienteCreditoHipotecario(inicialMinHipotecario,
                "70000002", "María", "López", "Casado", "912345678", "maria@mail.com", 12000,
                new Conyugue("70000009", "Jorge", "Díaz", "999888777", "jorge@mail.com")));
        clientes.agregar(new ClienteCreditoMivivienda(bonoBuenPagador, valorMaximoMivivienda, inicialMinMivivienda,
                "70000003", "Rosa", "Quispe", "Soltero", "955443322", "rosa@mail.com", 6000, null));

        Adicional est = new Adicional("AD01", "Estacionamiento", 35000, 10, "P01");
        Adicional dep = new Adicional("AD02", "Depósito", 12000, 5, "P01");
        Adicional coc = new Adicional("AD03", "Cocina equipada", 18000, 8, "P01");
        adicionales.agregarAdicional(est);
        adicionales.agregarAdicional(dep);
        adicionales.agregarAdicional(coc);
        adicionales.agregarAdicional(new Adicional("AD04", "Closets", 6000, 20, "P01"));
        adicionales.agregarAdicional(new Adicional("AD05", "Piso porcelanato", 9000, 15, "P01"));

        Paquete full = new Paquete("PK01", "Pack Full Equipado", 55000);
        full.agregarAdicional(new Adicional[]{est, dep, coc});
        adicionales.agregarPaquete(full);

        IngenieroResidente ingeniero = (IngenieroResidente) empleados.buscarPorUsuario("ingeniero");
        for (int i = 0; i < 4; i++) {
            obra.registrarAvance(ingeniero, "P01", "A", i, 100);
        }
        obra.registrarAvance(ingeniero, "P01", "B", 0, 80);
        obra.registrarAvance(ingeniero, "P01", "B", 1, 40);
    }
}
