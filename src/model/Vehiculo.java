package model;

public class Vehiculo implements Registrable {

    private String patente;
    private String tipo;
    private int capacidad;

    public Vehiculo(String patente, String tipo, int capacidad) {
        setPatente(patente);
        setTipo(tipo);
        setCapacidad(capacidad);
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        if (patente == null || patente.equals("")) {
            throw new IllegalArgumentException("La patente no puede estar vacia.");
        }
        this.patente = patente;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        if (tipo == null || tipo.equals("")) {
            throw new IllegalArgumentException("El tipo no puede estar vacio.");
        }
        this.tipo = tipo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que cero.");
        }
        this.capacidad = capacidad;
    }

    @Override
    public String mostrarResumen() {
        return "Vehiculo: " + patente +
                " | Tipo: " + tipo +
                " | Capacidad: " + capacidad + " pasajeros";
    }

    @Override
    public String toString() {
        return "Patente: " + patente +
                "\nTipo: " + tipo +
                "\nCapacidad: " + capacidad + " pasajeros";
    }
}
