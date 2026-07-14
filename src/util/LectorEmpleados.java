package util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import model.Direccion;
import model.Empleado;
import service.Gestion;


public class LectorEmpleados {

    //-------------------------------------------------- Cargar empleados
    public void cargarEmpleados(String rutaArchivo, Gestion gestor) {

        //******************** APERTURA Y LECTURA DEL ARCHIVO
        try {
            BufferedReader lector = new BufferedReader(new FileReader(rutaArchivo));

            // Omitir la primera fila
            String linea = lector.readLine();
            int numeroLinea = 1;

            // Recorre todas las lineas que contienen datos de empleados.
            while ((linea = lector.readLine()) != null) {
                numeroLinea++;

                try {
                    // Separa los datos usando el punto y coma del archivo TXT.
                    String[] datos = linea.split(";"); //tranforma todo texto

                    //------------------------------ Crear direccion
                    Direccion direccion = new Direccion(
                    datos[4],
                    datos[5],
                    datos[6],
                    datos[7]
                    );

                    // Convierte Texto -> Numero.
                    double sueldo = Double.parseDouble(datos[9]);
                    int aniosExperiencia = Integer.parseInt(datos[10]);

                    //------------------------------ Crea empleado
                    Empleado empleado = new Empleado(
                            datos[0],
                            datos[1],
                            datos[2],
                            datos[3],
                            direccion,
                            datos[8],
                            sueldo,
                            aniosExperiencia
                    );

                    // Agrega el empleado creado a la arraylist
                    gestor.agregarEmpleado(empleado);
                } catch (IllegalArgumentException error) {                    
                    System.out.println("Error en la linea " + numeroLinea + ": " + error.getMessage());
                }
            }

            // Cierra el archivo cuando termina la lectura.
            lector.close();
        } catch (IOException error) {  //error  captura         
            System.out.println("Error al leer el archivo: " + error.getMessage());
        }
    }
}
