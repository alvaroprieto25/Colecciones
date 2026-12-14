/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RepasoExamen;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 *
 * @author a.prietomartinbuit
 * El nombre de la clase en PascalCase no camelCase snake_case
 * kebab-case
 */
public class ColaImpresora {
    
    public static void main(String[] args){
        List<String> cola = new ArrayList<>();
        
        agregarDocumento(cola, "Examen prog");
        agregarDocumento(cola, "Examen ed");
        agregarDocumento(cola, "Examen bbdd");
        agregarDocumento(cola, "Examen ipe");
        agregarDocumento(cola, "Practica prog");
        agregarDocumento(cola, "Practica ed");
        agregarDocumento(cola, "Practica ipe");
        
        mostrarCola(cola);
        
        eliminarDocumentos(cola, List.of("Examen prog", "Practica prog"));
        
        mostrarCola(cola);
    }
    
    public static void agregarDocumento(List<String> cola, String documento){
        cola.add(documento);
    }
    
    public static void agregarDocumentoUrgente(List<String> cola, String documento) {
        cola.addFirst(documento);
    }
    
    // Saco el primer elemento lo muestro y lo elimino.
    public static void imprimir(List<String> cola){
        System.out.println("Imprimiendo " + cola.getFirst());
        cola.removeFirst();
    }
    
    public static void eliminarDocumento(List<String> cola, String documento) {
        cola.remove(documento);
    }
    
    public static void mostrarCola(List<String> cola){
        System.out.println(cola);
    }
    
    
    public static int contarDocumento(List<String> cola, String documento) {
        int indurain = 0;
        for(String elemento : cola) {
            if(elemento.equals(documento)){
                indurain++;
            }
        }
        return indurain;
    }
    
    //Eliminar los documentos de la cola que estan en la lista de documentos.
    public static void eliminarDocumentos(List<String> cola, List<String> documentos) {
        Iterator<String> iteradorCola = cola.iterator();
        
        while(iteradorCola.hasNext()) {
            String elemento = iteradorCola.next();
            
            if(documentos.contains(elemento)){
                iteradorCola.remove();
            }
        }
    }
   
}
