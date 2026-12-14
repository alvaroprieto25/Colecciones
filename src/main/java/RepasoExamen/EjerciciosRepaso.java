/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RepasoExamen;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

/**
 *
 * @author a.prietomartinbuit
 */
public class EjerciciosRepaso {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // ejercicio1(sc);
        //ejercicio2();
        //ejercicio3(sc);
        //ejercicio4(sc);
        //ejercicio5();
        //ejercicio6();
        //ejercicio7();
        //ejercicio8();
        //ejercicio9();
        ejercicio10();

    }

    public static void ejercicio1(Scanner sc) {
        List<String> playlist = new ArrayList<>(List.of("c1", "c2", "c3", "c4", "c5"));
        System.out.println(playlist.get(2));
        playlist.set(0, "c6");
        System.out.print("Elige la cancion a borrar: ");
        String buscado = sc.nextLine();
        playlist.remove(buscado);
        for (String nombre : playlist) {
            System.out.print(playlist.indexOf(nombre) + ". ");
            System.out.println(nombre);
        }
    }

    public static void ejercicio2() {
        List<String> colaCafeteria = new LinkedList<>();
        colaCafeteria.addLast("Pedro");
        colaCafeteria.addLast("Alberto");
        colaCafeteria.addLast("Santiago");
        colaCafeteria.addLast("Ada");
        System.out.println(colaCafeteria.getFirst());
        colaCafeteria.removeFirst();
        System.out.println("Ya tiene su primer bocadillo el primer chaval");
        colaCafeteria.addFirst("Vladimir");
        for (String nombre : colaCafeteria) {
            System.out.println(nombre);
        }
    }

    public static void ejercicio3(Scanner sc) {
        Set<String> invitados = new HashSet<>(List.of("Adolfo", "Rocío", "Ruperto", "Hernesto", "Ruperto"));
        System.out.println(invitados.size());
        System.out.println("Introduce un nombre");
        String nombre = sc.nextLine();
        if (invitados.contains(nombre)) {
            System.out.println("Este nombre se encuentra en la lista de invitados");
        } else {
            System.out.println("Este nombre NO se encuentra en la lista de invitados");
        }
        for (String invitado : invitados) {
            System.out.println(invitado);
        }
    }

    public static void ejercicio4(Scanner sc) {
        TreeSet<String> corredores = new TreeSet<>();

        corredores.add("Sergio");
        corredores.add("David");
        corredores.add("Andrei");
        corredores.add("Vika");
        corredores.add("David");
        corredores.add("Zelia");
        System.out.println("Corredores: " + corredores);
        System.out.print("Primero: ");
        System.out.println(corredores.first());
        System.out.print("Ultimo: ");
        System.out.println(corredores.last());

        TreeSet<Integer> dorsales = new TreeSet<>(List.of(23, 11, 32, 45, 67, 99, 47));
        System.out.print("Dorsales menores que 50: ");
        System.out.println(dorsales.headSet(50));
    }

    public static void ejercicio5() {
        Map<String, String> agenda = new HashMap<>();

        agenda.put("sergio", "12273");
        agenda.put("raul", "12243");
        agenda.put("pepe", "12256");
        agenda.put("maria", "12455");

        System.out.println("busco un contacto");
        System.out.println("el numero de telefono es :" + agenda.get("sergio"));

        System.out.println("sergio cambio de numero");
        agenda.put("sergio", "2345");
        System.out.println("ahora su8 numero es: " + agenda.get("sergio"));

        if (agenda.containsKey("mamá")) {
            System.out.println("este contacto existe");

        } else {
            System.out.println("añadiste a mamá");
            agenda.put("mamá", "56789");
        }

        System.out.println("tu agenda es :" + agenda.entrySet());

        for (Map.Entry<String, String> elemento : agenda.entrySet()) {
            System.out.print("Key: " + elemento.getKey() + "; ");
            System.out.print("Valor a la taza: " + elemento.getValue());
            System.out.println("");
        }

    }

    public static void ejercicio6() {
        Map<String, Integer> peliculasVotacion = new HashMap<>();
        List<String> votos = new ArrayList<>(List.of("Matrix", "Shrek", "Avatar", "Shrek", "Matrix", "Shrek", "Inception", "Avatar", "Avatar", "Avatar", "Avatar"));

        for (String elemento : votos) {
            if (peliculasVotacion.containsKey(elemento)) {
                peliculasVotacion.put(elemento, peliculasVotacion.get(elemento) + 1);
            } else {
                peliculasVotacion.put(elemento, 1);
            }
        }
        System.out.println(peliculasVotacion);

        /*
        List<Map.Entry<String, Integer>> listaPelis = new ArrayList<>(peliculasVotacion.entrySet());
        listaPelis.sort(Map.Entry.comparingByValue());
        System.out.println("Mas vista: " + listaPelis.getLast());
         */
        String peliculaMasVista = "";
        int mayorValor = 0;
        for (Map.Entry<String, Integer> entry : peliculasVotacion.entrySet()) {
            if (entry.getValue() > mayorValor) {
                mayorValor = entry.getValue();
                peliculaMasVista = entry.getKey();
            }
        }

        System.out.println(peliculaMasVista);
    }

    public static void ejercicio7() {
        List<String> hashtags = new ArrayList<>(List.of("#viaje", "#verano", "#playa", "#viaje", "#sol", "#playa", "#amigos"));
        System.out.println(hashtags);
        Set<String> sinRepetidos = new HashSet<>(hashtags);
        System.out.println(sinRepetidos);
        Set<String> orden = new TreeSet<>(sinRepetidos);
        System.out.println(orden);
    }

    public static void ejercicio8() {
        Set<String> amigosAna = new HashSet<>(List.of("Carlos", "Elena", "Lucía", "Marcos"));
        Set<String> amigosLuis = new HashSet<>(List.of("Elena", "Marcos", "Sofía", "Pablo"));

        Set<String> copy1 = new HashSet<String>(amigosAna);
        Set<String> copy2 = new HashSet<String>(amigosLuis);
        Set<String> amigosComun = new HashSet<>(copy1);
        amigosComun.retainAll(copy2);
        System.out.println(amigosComun);
        Set<String> todos = new HashSet<>(copy1);
        todos.addAll(copy2);
        System.out.println(todos);
        Set<String> noLuis = new HashSet<>(copy1);
        noLuis.removeAll(copy2);
        System.out.println(noLuis);
    }

    public static void ejercicio9() {
        LinkedList<String> historial = new LinkedList<>();
        historial.push("google.com");
        historial.push("youtube.com");
        historial.push("github.com");
        historial.push("stackoverflow.com");
        System.out.println("Página actual: " + historial.peek());
        historial.pop();
        System.out.println("Acabas de salir de " + historial.peek());
        historial.pop();
        System.out.println("Acabas de salir de " + historial.peek());
        System.out.println("Página actual: " + historial.peekLast());

    }

    public static void ejercicio10() {
        HashMap<String, ArrayList<Double>> gastos = new HashMap<>();

        gastos.put("Comida", new ArrayList<>(List.of(50.50, 40.20)));
        gastos.put("Transporte", new ArrayList<>(List.of(20.20, 10.50)));
        gastos.put("Ocio", new ArrayList<>(List.of(30.40, 40.0)));
        
        System.out.println(gastos);
        
        // Registrar gastos
        registrarGasto(gastos, "Comida", 100);
        registrarGasto(gastos, "Transporte", 90.0);
        registrarGasto(gastos, "Ocio", 10.0);
        registrarGasto(gastos, "Comida", 65.99);
        registrarGasto(gastos, "Transporte", 2.99);
        registrarGasto(gastos, "Ocio", 35.5);

        for (Map.Entry<String, ArrayList<Double>> elemento : gastos.entrySet()) {

            System.out.println("Categoría: " + elemento.getKey() + elemento.getValue());
            
            double total = 0;
            for (Double gastosC: elemento.getValue()) {
                total += gastosC;
            }
            System.out.println("Total de gastos: " + total);
            
        }
    }

    public static void registrarGasto(HashMap<String, ArrayList<Double>> mapa, String categoría, double cantidad) {
        ArrayList<Double> cantidades = mapa.getOrDefault(categoría, new ArrayList<Double>());
        cantidades.add(cantidad);
        mapa.put(categoría, cantidades);
    }
    
    public static void registrarGasto2(HashMap<String, ArrayList<Double>> mapa, String categoria, double cantidad) {
        if (!mapa.containsKey(categoria)) {
            mapa.put(categoria, new ArrayList<>());
        }
        mapa.get(categoria).add(cantidad);
    }
    
}
