package service;

import java.util.ArrayList;
import model.Empleado;

public class Gestion {
    private ArrayList<Empleado> empleados;    
    //Array que guarda empleados registrados
    
//Se crea arraylist
    public Gestion() {
        empleados = new ArrayList<Empleado>();
    }

 
    
    //Validacion llegada Empleado, no vacio
    public boolean agregarEmpleado(Empleado empleado) {
        if (empleado == null) {
            return false;
        }

        empleados.add(empleado);
        return true;
    }
    
    
    //Muestra todo array
    public ArrayList<Empleado> listarEmpleados() {
        return empleados;
    }

    //Filtro por cargo: guardar empleado por cargo indicado
    public ArrayList<Empleado> filtrarEmpleadosPorCargo(String cargo) {
        
        ArrayList<Empleado> empleadosFiltrados = new ArrayList<Empleado>(); //lista auxiliar

        if (cargo == null || cargo.equals("")) {
            return empleadosFiltrados;
        }

        // Cada coincidencia se agrega a la nueva coleccion de resultados.
        for (Empleado empleado : empleados) {
            if (empleado.getCargo().equals(cargo)) {
                empleadosFiltrados.add(empleado);
            }
        }

        return empleadosFiltrados;
    }
}
