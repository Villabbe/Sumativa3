package model;

/**
 * Representa la direccion de una persona vinculada a la agencia.
 */
public class Direccion {

    //Atributos de la Clase: Direccion
    //********************************          
    private String calle;
    private String numero;
    private String comuna;
    private String region;
  
    
    public Direccion(String calle, String numero, String comuna, String region) {
        setCalle(calle);
        setNumero(numero);
        setComuna(comuna);
        setRegion(region);
    }

    
    //----------------------------------------------Getters y Setting: Calle
    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        if (calle == null || calle.matches("\\s*")) {
            throw new IllegalArgumentException("La calle no puede estar vacia.");
        }
        this.calle = calle;
    }

     //----------------------------------------------Getters y Setting: numero
    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        if (numero == null || numero.matches("\\s*")) {
            throw new IllegalArgumentException("El numero no puede estar vacio.");
        }
        this.numero = numero;
    }
     //----------------------------------------------Getters y Setting: Comuna
    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        if (comuna == null || comuna.matches("\\s*")) {
            throw new IllegalArgumentException("La comuna no puede estar vacia.");
        }
        this.comuna = comuna;
    }
     //----------------------------------------------Getters y Setting: Region
    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        if (region == null || region.matches("\\s*")) {
            throw new IllegalArgumentException("La region no puede estar vacia.");
        }
        this.region = region;
    }

    
    // Tranforma Objeto(Direccion) a Texto, para mostrar consola
    public String toString() {
        return calle + " #" + numero + ", " + comuna + ", " + region;
    }
}
