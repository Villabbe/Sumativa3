package model;



public class Empleado extends Persona implements Registrable {  //implements: clase empleado usa interfaz registable
//Hereda de persona, y agrega de empleado
    //por implements debe tener "mostrarResumen()"

    
    //------- ATRIBUTOS
    private String cargo;
    private double sueldo;
    private int aniosExperiencia;
    
    
//------------------------------Constructor
    
    public Empleado(String rut, String nombre, String telefono, String correo,
                    Direccion direccion, String cargo, double sueldo, int aniosExperiencia) {

        super(rut, nombre, telefono, correo, direccion);
        setCargo(cargo);
        setSueldo(sueldo);
        setAniosExperiencia(aniosExperiencia);
    }
//----------------------------------
    
    //----------------------------------------------Getters y Setting: Cargo
    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        if (cargo == null || cargo.equals("")) {
            throw new IllegalArgumentException("El cargo no puede estar vacio.");
        }
        this.cargo = cargo;
    }
    //----------------------------------------------Getters y Setting: Sueldo
    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        if (sueldo <= 0) {
            throw new IllegalArgumentException("El sueldo debe ser mayor que cero.");
        }
        this.sueldo = sueldo;
    }
    //----------------------------------------------Getters y Setting: Años Exp
    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void setAniosExperiencia(int aniosExperiencia) {
        if (aniosExperiencia < 0) {
            throw new IllegalArgumentException("Los anios de experiencia no pueden ser negativos.");
        }
        this.aniosExperiencia = aniosExperiencia;
    }

 
  
// Muestra los datos del empleado, pero resumida.
//
// @Override: indica que este metodo viene de una interfaz o clase superior.
// En este caso, viene de la interfaz Registrable,
// que exige crear el metodo mostrarResumen().
    
  
    public String mostrarResumen() {
        return "Empleado: " + getNombre() +
                " | Cargo: " + cargo +
                " | Experiencia: " + aniosExperiencia + " anios";
    }


  
    public String toString() {
        return super.toString() +  //Usa Personas y agrega lo de empleado.(Determinado en extends Persona)
                "\nCargo: " + cargo +
                "\nSueldo: $" + sueldo +
                "\nAños de experiencia: " + aniosExperiencia;
    }
}
