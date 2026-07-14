package data;

import java.util.ArrayList;
import model.Empleado;
import model.Registrable; //Uso Interfaz registable (Model/Registrable.java) 
import model.Vehiculo;


public class GestorEntidades {

    // Lista creada donde se guardan los objetos Registrable
    private ArrayList<Registrable> entidades;

    // Constructor: crea la lista vacia al iniciar el gestor.
    public GestorEntidades() {
        entidades = new ArrayList<Registrable>();
    }

    // Agrega una entidad registrable a la lista.
    //validar que no sea null
    public void agregarEntidad(Registrable entidad) {
        if (entidad == null) {
            throw new IllegalArgumentException("La entidad no puede ser nula.");
        }
        entidades.add(entidad);
    }

    // Recorre la lista y junta los resumenes
    public String listarResumenes() {
        StringBuilder resumenes = new StringBuilder();

        // Si lista esta vacia, informa -no hay registros-.
        if (entidades.isEmpty()) {
            return "No hay entidades registradas.";
        }

        // Recorre cada entidad guardada, reconoce su tipo y obtiene su resumen. INSTANCEOF
        for (Registrable entidad : entidades) {
            if (entidad instanceof Empleado) {
                resumenes.append("[Empleado] ");
            } else if (entidad instanceof Vehiculo) {
                resumenes.append("[Vehiculo] ");
            }

            resumenes.append(entidad.mostrarResumen()).append("\n");
        }

        return resumenes.toString();
    }

    // Devuelve la cantidad de entidades guardadas en la lista.
    public int contarEntidades() {
        return entidades.size();
    }
}
