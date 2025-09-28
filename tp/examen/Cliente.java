package tp.examen;

import java.util.*;

public class Cliente extends Persona{
    private String objeto;
    
    public Cliente(String nombre, String id, String objeto){
        super(nombre, id);
        this.objeto = objeto;
    }
    
    public String toString(){
        return getName() + ": " + objeto;
    }
    
    public void EstadoActual(){
        Vendedor vendedor = getVendedor();
        if (vendedor == null) {
            System.out.println("No está siendo atendido por ningún vendedor");
        } else {
            System.out.println("Atendido por " + vendedor.getName());
        }
    }
    
    @Override
    public boolean equals(Object obj){
        if (this == obj){
            return true;
        }
        if (this == null || !(obj instanceof Cliente)){
            return false;
        }
        Cliente other = (Cliente) obj;
        return Objects.equals(this.getId(), other.getId());
    }
    
    @Override
    public int hashCode(){
        return Objects.hash(getId());
    }
}