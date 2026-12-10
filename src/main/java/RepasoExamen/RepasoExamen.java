/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RepasoExamen;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 *
 * @author a.prietomartinbuit
 */
public class RepasoExamen {
    
    public static void main(String[] args) {
        // En el examen veo que me piden una lista.
        List<String> nombres = new ArrayList<>(List.of("Juan", "Nestor", "Benito"));
        List<String> nombres2 = new ArrayList<>(Arrays.asList("Juan", "Nestor", "Benito"));
        System.out.println(nombres);
        System.out.println(nombres2);
        
        Iterator<String> iteradorNombres = nombres.iterator();
        
        while(iteradorNombres.hasNext()){
            String actual = iteradorNombres.next();
        }
        
        
        // Si en el examen piden una coleccion
        Set<Integer> numeros = new HashSet<>();
        numeros.add(3);
        numeros.add(4);
        boolean insercion = numeros.add(3); // Devuelve un booleano
        
        // Devuelve true y por tanto entra en condicional
        if(numeros.add(5)){
            System.out.println("El numero no esta en la coleccion");
        }
        
        if(!numeros.add(5)){
            System.out.println("El numero esta repetido");
        }
        
        System.out.println(numeros.size());
        
        
        
        
        
        
        // Si en el examen me piden un mapa
        Map<String, Integer> telefonos = new HashMap<>();
        
        telefonos.put("Alfonso", 987654321);
        
        System.out.println(telefonos);
        
        
    }
    
}
