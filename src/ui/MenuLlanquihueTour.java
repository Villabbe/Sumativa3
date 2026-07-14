package ui;

import data.GestorEntidades;
import javax.swing.JOptionPane;
import model.Direccion; // Permite crear la direccion del empleado.
import model.Empleado; // Permite crear empleados.
import model.Vehiculo; // Permite crear vehiculos.

// Clase que muestra el menu visual.
public class MenuLlanquihueTour {

    //guarda los empleados registrados.
    private GestorEntidades gestor;

    // Constructor: prepara el gestor antes de mostrar el menu.
    public MenuLlanquihueTour() {
        gestor = new GestorEntidades();
    }

    // Metodo principal: inicia el menu.
    public static void main(String[] args) {
        MenuLlanquihueTour menu = new MenuLlanquihueTour();
        menu.mostrarMenu();
    }

    // ------------------------------------------------------------
    // PASO A: CREAR EL MENU VISUAL.
    // Muestra opciones con JOptionPane (ventanas simples).
    // ------------------------------------------------------------
    public void mostrarMenu() {
        int opcion = 0;

        // Repite el menu hasta que el usuario elija salir.
        do {
            // Pide una opcion usando una ventana.
            String textoOpcion = JOptionPane.showInputDialog(
                    null,
                    "MENU LLANQUIHUE TOUR\n\n"
                    + "1. Registrar empleado\n"
                    + "2. Registrar vehiculo\n"
                    + "3. Listar registros\n"
                    + "4. Ver cantidad de registros\n"
                    + "5. Salir\n\n"
                    + "Ingrese una opcion:",
                    "Llanquihue Tour",
                    JOptionPane.QUESTION_MESSAGE);

            // Si el usuario cierra la ventana, se toma como salir.
            if (textoOpcion == null) {
                opcion = 5;
            } else {
                try {
                    // Convierte el texto ingresado a numero entero.
                    opcion = Integer.parseInt(textoOpcion);

                    // switch: permite elegir que accion ejecutar segun la opcion.
                    switch (opcion) {
                        case 1:
                            registrarEmpleado();
                            break;
                        case 2:
                            registrarVehiculo();
                            break;
                        case 3:
                            listarRegistros();
                            break;
                        case 4:
                            mostrarCantidad();
                            break;
                        case 5:
                            JOptionPane.showMessageDialog(null, "Programa finalizado.");
                            break;
                        default:
                            // Se muestra cuando el numero no existe en el menu.
                            JOptionPane.showMessageDialog(null, "Opcion no valida.");
                            break;
                    }
                } catch (NumberFormatException error) {
                    // Captura el error si el usuario no escribe un numero.
                    JOptionPane.showMessageDialog(null, "Debe ingresar un numero.");
                } catch (IllegalArgumentException error) {
                    // Captura errores de datos vacios o invalidos.
                    JOptionPane.showMessageDialog(null, error.getMessage());
                }
            }
        } while (opcion != 5);
    }

    // ------------------------------------------------------------
    // PASO B: CONECTAR EL MENU CON EMPLEADO Y GESTORENTIDADES.
    // Crea un empleado y lo guarda usando el gestor.
    // ------------------------------------------------------------
    private void registrarEmpleado() {
        // Datos heredados desde Persona.
        String rut = pedirTexto("Ingrese rut:");
        String nombre = pedirTexto("Ingrese nombre:");
        String telefono = pedirTexto("Ingrese telefono:");
        String correo = pedirTexto("Ingrese correo:");

        // Datos para crear la direccion.
        String calle = pedirTexto("Ingrese calle:");
        String numero = pedirTexto("Ingrese numero:");
        String comuna = pedirTexto("Ingrese comuna:");
        String region = pedirTexto("Ingrese region:");

        // Datos propios de Empleado.
        String cargo = pedirTexto("Ingrese cargo:");
        double sueldo = pedirDouble("Ingrese sueldo:");
        int aniosExperiencia = pedirInt("Ingrese anios de experiencia:");

        // Crea los objetos con los datos ingresados.
        Direccion direccion = new Direccion(calle, numero, comuna, region);
        Empleado empleado = new Empleado(rut, nombre, telefono, correo,
                direccion, cargo, sueldo, aniosExperiencia);

        // Guarda el empleado en el gestor.
        gestor.agregarEntidad(empleado);
        JOptionPane.showMessageDialog(null, "Empleado registrado correctamente.");
    }

    // Registra un vehiculo y lo guarda en el gestor.
    private void registrarVehiculo() {
        String patente = pedirTexto("Ingrese patente:");
        String tipo = pedirTexto("Ingrese tipo de vehiculo:");
        int capacidad = pedirInt("Ingrese capacidad de pasajeros:");

        Vehiculo vehiculo = new Vehiculo(patente, tipo, capacidad);

        gestor.agregarEntidad(vehiculo);
        JOptionPane.showMessageDialog(null, "Vehiculo registrado correctamente.");
    }

    // Muestra los resumenes guardados en el gestor.
    private void listarRegistros() {
        JOptionPane.showMessageDialog(null, gestor.listarResumenes());
    }

    // Muestra cuantos registros hay guardados.
    private void mostrarCantidad() {
        JOptionPane.showMessageDialog(null,
                "Cantidad de registros: " + gestor.contarEntidades());
    }

    // Pide un texto con ventana 
    private String pedirTexto(String mensaje) {
        String texto = JOptionPane.showInputDialog(null, mensaje);

        if (texto == null || texto.equals("")) {
            throw new IllegalArgumentException("El dato no puede estar vacio.");
        }

        return texto;
    }

    // Pide un numero entero (sin decimales).
    private int pedirInt(String mensaje) {
        String texto = pedirTexto(mensaje);

        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("Debe ingresar un numero entero.");
        }
    }

    // Pide un numero decimal.
    private double pedirDouble(String mensaje) {
        String texto = pedirTexto(mensaje);

        try {
            return Double.parseDouble(texto);
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("Debe ingresar un numero valido.");
        }
    }
}
