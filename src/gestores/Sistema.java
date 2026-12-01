package gestores;

import inmuebles.Duplex;
import inmuebles.Flat;
import inmuebles.Penthouse;
import inmuebles.Proyecto;
import personas.Administrador;
import personas.AsesorInmobiliario;
import personas.ClienteContado;
import personas.ClienteCreditoHipotecario;
import personas.ClienteCreditoMivivienda;
import personas.Conyugue;
import personas.Empleado;
import ventas.Adicional;
import ventas.Paquete;

public class Sistema {
    public static final double DESCUENTO_CONTADO = 0.05;
    public static final double INICIAL_MIN_CONTADO = 0.20;
    public static final double INICIAL_MIN_HIPOTECARIO = 0.10;
    public static final double INICIAL_MIN_MIVIVIENDA = 0.075;
    public static final double BONO_BUEN_PAGADOR = 25000;
    public static final double VALOR_MAXIMO_MIVIVIENDA = 488800;

    public static GestorEmpleados empleados = new GestorEmpleados();
    public static GestorProyectos proyectos = new GestorProyectos();
    public static GestorClientes clientes = new GestorClientes();
    public static GestorAdicionales adicionales = new GestorAdicionales();
    public static GestorVentas ventas = new GestorVentas();

    public static Empleado usuarioActual;

    private static boolean datosCargados = false;

    public static void cargarDatosPrueba() {
        if (datosCargados) return;
        datosCargados = true;

        empleados.agregar(new Administrador("11111111", "Ana", "Torres", "admin", "admin123"));
        empleados.agregar(new AsesorInmobiliario("22222222", "Luis", "Ramos", "asesor", "asesor123"));

        proyectos.agregarProyecto(new Proyecto("P01", "Condominio Los Álamos", "Av. Primavera 123", "Surco", "2", 15, null, null));

        proyectos.agregarUnidad(new Flat("A-301", "A", 3, 70, 0, 2, "Interior", 4000, "flat", "Disponible"));
        proyectos.agregarUnidad(new Flat("A-801", "A", 8, 85, 0, 3, "Exterior", 4200, "flat", "Disponible"));
        proyectos.agregarUnidad(new Duplex("B-1203", "B", 12, 110, 25, 3, "Exterior", 4500, "duplex", "Disponible"));
        proyectos.agregarUnidad(new Penthouse("B-1501", "B", 15, 150, 60, 4, "Exterior", 5200, "penthouse", "Disponible"));

        clientes.agregar(new ClienteContado(DESCUENTO_CONTADO, INICIAL_MIN_CONTADO,
                "70000001", "Carlos", "Pérez", "Soltero", "987654321", "carlos@mail.com", 25000, null));
        clientes.agregar(new ClienteCreditoHipotecario(INICIAL_MIN_HIPOTECARIO,
                "70000002", "María", "López", "Casado", "912345678", "maria@mail.com", 12000,
                new Conyugue("70000009", "Jorge", "Díaz", "999888777", "jorge@mail.com")));
        clientes.agregar(new ClienteCreditoMivivienda(BONO_BUEN_PAGADOR, VALOR_MAXIMO_MIVIVIENDA, INICIAL_MIN_MIVIVIENDA,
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
    }
}
