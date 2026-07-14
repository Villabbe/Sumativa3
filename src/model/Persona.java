package model;


public class Persona {   //Es -clase Base-, 

    
//--------------------
// ATRIBUTOS de la clase(Persona)   
//------------------   
    private String rut;
    private String nombre;
    private String telefono;
    private String correo;
    private Direccion direccion;
    

    public Persona(String rut, String nombre, String telefono, String correo, Direccion direccion) {
        setRut(rut);
        setNombre(nombre);
        setTelefono(telefono);
        setCorreo(correo);
        setDireccion(direccion);
    }

    
    //----------------------------------------Getters y Setting
    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.equals("")) {
            throw new IllegalArgumentException("El rut no puede estar vacio.");
        }
        this.rut = rut;
    }
//----------------------------------------Getters y Setting
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.matches("\\s*")) {
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        this.nombre = nombre;
    }
//----------------------------------------Getters y Setting
    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.equals("")) {
            throw new IllegalArgumentException("El telefono no puede estar vacio.");
        }

        try {
            Integer.parseInt(telefono);
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("El telefono solo puede contener numeros.");
        }
        this.telefono = telefono;
    }
//----------------------------------------Getters y Setting
    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if (correo == null || correo.equals("")) {
            throw new IllegalArgumentException("El correo no puede estar vacio.");
        }
        this.correo = correo;
    }
//----------------------------------------Getters y Setting
    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        if (direccion == null) {
            throw new IllegalArgumentException("La direccion no puede ser nula.");
        }
        this.direccion = direccion;
    }

    
    public String toString() {        //Objeto -> texto
        return "Rut: " + rut +
                "\nNombre: " + nombre +
                "\nTelefono: " + telefono +
                "\nCorreo: " + correo +
                "\nDireccion: " + direccion;
    }
}
