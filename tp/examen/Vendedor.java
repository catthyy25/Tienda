package tp.examen;

import java.util.*;

public class Vendedor extends Persona{
    private Set<Persona> clienteLista;
    
    public Vendedor(String nombre, String id){
        super(nombre, id);
        this.clienteLista = new HashSet<>();
    }
    
    public boolean isMember(Persona persona){
        if (persona == null){
            return false;
        }
        if (!(clienteLista.contains(persona))){
            return false;
        }
        return true;
    }
    
    public boolean add(Persona persona){
        if (persona == null){
            return false;
        }
        if (clienteLista.contains(persona)){
            return false;
        }
        if (!(persona instanceof Cliente)){
            return false;
        }
        clienteLista.add(persona);
        persona.setVendedor(this);
        return true;
    }
    
    public boolean remove(String id){
        Iterator<Persona> iterator = clienteLista.iterator();
        while(iterator.hasNext()){
            Persona persona = iterator.next();
            if (persona.getId().equals(id)){
                iterator.remove();
                persona.setVendedor(null);
                return true;
            }
        }
        return false;
    }
    
    public List<Persona> getClient(){
        List<Persona> sortedClientList = new ArrayList<>(clienteLista);
        sortedClientList.sort(new Comparator<Persona>(){
            public int compare(Persona p1, Persona p2){
                int comp = p1.getName().compareTo(p2.getName());
                if (comp == 0){
                    return p1.getId().compareTo(p2.getId());
                }
                return comp;
            }
        });
        return sortedClientList;
    }
    
    public void EstadoActual(){
        System.out.println("Lista ordenada de clientes atendidos por " + getName() + ": ");
        List<Persona> lista = new ArrayList<>(clienteLista);
        lista.sort(new Comparator<Persona>(){
            public int compare(Persona p1, Persona p2){
                return p1.getId().compareTo(p2.getId());
            }
        });
        for (Persona persona : lista){
            System.out.println(persona.toString());
        }
    }
    
}