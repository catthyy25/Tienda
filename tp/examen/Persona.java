package tp.examen;

import java.util.*;

/**
 * Esta clase representa una persona en el sistema.
 * @author: Cathaysa Moreno.
 * @version: 28/09/2025-16:36
 */
public abstract class Persona{
    private String nombre; 
    private String id;
    private Vendedor vendedor;
    
    /**
     * Constructor de la clase Person.
     * @param nombre: Nombre de la persona.
     * @param id: ID de la persona.
     */
    public Persona(String nombre, String id){
        this.nombre = nombre;
        this.id = id;
        this.vendedor = null;
    }
    
    /**
     * Metodo getter para obtener el ID de la persona.
     * @return id.
     */
    public String getId(){
        return id;
    }
    
    /**
     * Metodo getter para obtener el nombre de la persona.
     * @return nombre.
     */
    public String getName(){
        return nombre;
    }
    
    /**
     * Metodo para obtener el estado actual de la persona.
     */
    public abstract void EstadoActual();
    
    public Vendedor getVendedor(){
        return vendedor;
    }
    
    public void setVendedor(Vendedor vendedor){
        this.vendedor = vendedor;
    }
    
    @Override
    public boolean equals(Object obj){
        if (this == obj){
            return true;
        }
        if (this == null || !(obj instanceof Persona)){
            return false;
        }
        Persona other = (Persona) obj;
        return Objects.equals(this.getName(), other.getName()) && Objects.equals(this.getId(), other.getId());
    }
    
    @Override
    public int hashCode(){
        return Objects.hash(getName(), getId());
    }
    
    public int compareTo(Persona other){
        return this.getId().compareTo(other.getId());
    }
}