package model;

/**
 * Define el comportamiento comun para las entidades que pueden registrarse
 * dentro del sistema.
 */
public interface Registrable {

    /**
     * Entrega un resumen simple de la entidad registrada.
     *
     * @return texto con los datos principales de la entidad
     */
    String mostrarResumen();
}
