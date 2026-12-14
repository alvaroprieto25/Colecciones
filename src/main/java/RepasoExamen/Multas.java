/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RepasoExamen;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 *
 * @author a.prietomartinbuit
 */
public class Multas {
    public static void main(String[] args){
        Map<String, Set<String>> multas = new HashMap<>();
        
        
    }
    
    // Nota: 2,5
    public static void insertarMulta(Map<String, Set<String>> multas, String matricula, String multa) {
        //Version Alvaro
        Set<String> multasMatricula = multas.getOrDefault(matricula, new HashSet<>());
        multasMatricula.add(multa);
        multas.put(matricula, multasMatricula);
        
        //Version IA
        if(!multas.containsKey(matricula)){
            multas.put(matricula, new HashSet<>());
        }
        multas.get(matricula).add(multa);
    }
    
    public static void pagarMulta(Map<String, Set<String>> multas, String matricula, String multa){
        System.out.println("Pagando la multa");
        multas.get(matricula).remove(multa);
    }
    
    //Devolver todas las matriculas que tengan la multa que se le pasa
    public static Map<String, Set<String>> cochesConMulta(Map<String, Set<String>> multas, String multa) {
        Map<String, Set<String>> matriculasConMulta = new HashMap<>();
        for(Map.Entry<String, Set<String>> elemento : multas.entrySet()) {
            Set<String> multasCoche = elemento.getValue();
            
            if(multasCoche.contains(multa)){
                matriculasConMulta.put(elemento.getKey(), elemento.getValue());
            }
        }
        
        return matriculasConMulta;
    }
    
}
