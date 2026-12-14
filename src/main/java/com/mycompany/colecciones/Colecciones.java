/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.colecciones;

import RepasoExamen.ColaImpresora;
import RepasoExamen.EjerciciosRepaso;
import RepasoExamen.Multas;
import RepasoExamen.RepasoExamen;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 *
 * @author a.prietomartinbuit
 */
public class Colecciones {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //ejercicio1();
        //ejercicio2(sc);
        //ejercicio3();
        //ejercicio4();
        //ejercicio5(sc);
        //ejercicio6();
        //ejercicio7(sc);
        //ejercicio8(sc);
        //ejercicio9(sc);
        //ejercicio10(sc);
        //RepasoExamen.main(args);
        //EjerciciosRepaso.main(args);
        //ColaImpresora.main(args);
        Multas.main(args);
    }

    public static void ejercicio1() {
        List<String> listaCompra = new ArrayList<>();

        listaCompra.add("pan");
        listaCompra.add("leche");
        listaCompra.add("huevos");
        listaCompra.add("fruta");

        System.out.println("Numero de elementos: " + listaCompra.size());

        listaCompra.addFirst("cafe");
        // listaCompra.add(0, "cafe");
        listaCompra.set(2, "bebida de avena");
        listaCompra.remove(3);

        int contador = 1;
        for (String item : listaCompra) {
            System.out.println(contador + ". " + item);
            contador++;
        }
    }

    public static void ejercicio2(Scanner sc) {
        List<Integer> notas = new ArrayList<>();
        int nota = 0;
        do {
            try {
                System.out.print("Introduce una nota: ");
                nota = sc.nextInt();

                if (nota != -1) {
                    if (nota < 0 || nota > 10) {
                        throw new IllegalArgumentException();
                    } else {
                        notas.add(nota);
                    }
                }
            } catch (InputMismatchException e) {
                System.out.println("El tipo no es correcto");
                sc.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println("Ese numero no se puede tete");
            }
        } while (nota != -1);
        // Comprobar la lista que no sea vacia (como su corazon latino de sangre caliente)

        if (notas.isEmpty()) {
            System.out.println("Mensaje noseq");
        } else {
            double media = 0;
            int maximo = Integer.MIN_VALUE, minimo = Integer.MAX_VALUE, nAprobados = 0;
            for (int i = 0; i < notas.size(); i++) {
                int notaActual = notas.get(i);
                media += notaActual;

                // Maximo
                if (maximo < notaActual) {
                    maximo = notaActual;
                }

                // Minimo
                if (minimo > notaActual) {
                    minimo = notaActual;
                }

                if (notaActual >= 5) {
                    nAprobados++;
                }
            }

            media = media / (double) notas.size();
            System.out.println("Media: " + media);
            System.out.println("Maxima: " + maximo);
            System.out.println("Minima: " + minimo);
            System.out.println("Aprobados: " + nAprobados);
        }
    }

    public static void ejercicio3() {
        List<Integer> numeros = new ArrayList<>(List.of(10, 20, 30, 1, 2));

        // ¿Que hace numeros.remove(1)? Elimina la segunda posicion, correspondiente al elemento 20.
        System.out.println(numeros);

        numeros.remove(Integer.valueOf(1));

        System.out.println(numeros);
        try {
            numeros.remove(10);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Esta fuera del rango");
        }
    }

    public static void ejercicio4() {
        // PARTE 1
        List<Integer> numeros = new ArrayList<>(List.of(3, 8, 12, 5, 6, 7));
        System.out.println("Numericos parte 1: " + numeros);
        try {
            for (Integer elemento : numeros) {
                if (elemento % 2 == 0) {
                    numeros.remove(elemento);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Ande vas modifcando en un foreach");
        }
        System.out.println("Numericos parte 1 (post borrado): " + numeros);

        // PARTE 2
        List<Integer> numeros2 = new ArrayList<>(List.of(3, 8, 12, 5, 6, 7));
        System.out.println("Numericos parte 2: " + numeros2);
        Iterator<Integer> iterador = numeros2.iterator();
        Integer num;
        while (iterador.hasNext()) {
            num = iterador.next();
            if (num % 2 == 0) {
                iterador.remove();
            }
        }
        System.out.println("Numericos parte 2 (post borrado): " + numeros2);

    }

    public static void ejercicio5(Scanner sc) {
        Set<String> nombres = new LinkedHashSet<>();
        String nombre;
        do {
            System.out.println("Introduce un nombre nuevo.");
            nombre = sc.nextLine();
            if (!nombre.equalsIgnoreCase("fin")) {
                if (!nombres.add(nombre)) {
                    System.out.println("Que no repitas leñe.");
                }
            }
        } while (!nombre.equalsIgnoreCase("fin"));
        System.out.println(nombres);
    }

    public static void ejercicio6() {
        Set<String> football = new HashSet<>();
        football.add("Ana");
        football.add("Luis");
        football.add("Marta");
        football.add("Pablo");

        Set<String> baloncesto = new HashSet<>();
        baloncesto.add("Marta");
        baloncesto.add("Pablo");
        baloncesto.add("Sara");

        Set<String> ambas = new HashSet<>(football);
        ambas.retainAll(baloncesto);
        System.out.println("Estan en ambas: " + ambas);

        Set<String> todos = new HashSet<>(football);
        todos.addAll(baloncesto);
        System.out.println("Todos: " + todos);

        Set<String> soloFut = new HashSet<>(football);
        soloFut.removeAll(baloncesto);
        System.out.println("Hace solo fútbol: " + soloFut);

        Set<String> soloBal = new HashSet<>(baloncesto);
        soloBal.removeAll(football);
        soloFut.addAll(soloBal);
        System.out.println("En una sola actividad: " + soloFut);
    }

    public static void ejercicio7(Scanner sc) {

        Map<String, String> contactos = new TreeMap<>();
        int opcion;

        do {

            System.out.println("\n--- Agenta telefonica");
            System.out.println("1. Anadir contacto");
            System.out.println("2. Buscar telefono por nombre");
            System.out.println("3. Borrar contacto");
            System.out.println("4. Listar contactos en orden alfabético");
            System.out.println("5. Salir");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    System.out.println("Introduce un nombre");
                    String nombre = sc.nextLine();
                    if (contactos.containsKey(nombre)) {
                        System.out.println("este contacto ya existe quieres cambiar el numero?: si/no");
                        String respuesta = sc.nextLine();
                        if (respuesta.equalsIgnoreCase("si")) {
                            System.out.println("Introduce un numero nuevo");
                            String numeroNuevo = sc.nextLine();
                            contactos.put(nombre, numeroNuevo);
                            System.out.println("nuevo numero añadido correctamente");
                        }

                    } else {
                        System.out.println("introduce el telefono");
                        String numero = sc.nextLine();
                        contactos.put(nombre, numero);
                        System.out.println("el nombre se ha guardado correctamente");

                    }
                    break;
                case 2:
                    System.out.println("dime que nombre  quieres buscar ");
                    nombre = sc.nextLine();

                    if (contactos.containsKey(nombre)) {
                        System.out.println(" el telefono es: " + contactos.get(nombre));
                    } else {
                        System.out.println("este contacto no existe");
                    }
                    break;
                case 3:
                    System.out.println("dame  nombre de contacto que quieres borrar");
                    String nombreBorrar = sc.nextLine();

                    if (contactos.containsKey(nombreBorrar)) {
                        contactos.remove(nombreBorrar);
                        System.out.println("Borras el contacto");
                    } else {
                        System.out.println("este contacto no existe ");
                    }
                    break;

                case 4:
                    for (String lista : contactos.keySet()) {
                        System.out.println("Nombre: " + lista);
                        System.out.println("telefono: " + contactos.get(lista));
                    }
                    break;
                default:
                    System.out.println("opcion incorrecta");
                    break;
            }
        } while (opcion != 5);
    }

    public static void ejercicio8(Scanner sc) {
        System.out.println("Introduce una frase: ");
        String frase = sc.nextLine();
        Map<String, Integer> palabricas = new LinkedHashMap<>();

        String[] p = frase.split(" ");
        for (String palabra : p) {
            int cuantas = palabricas.getOrDefault(palabra, -1);
            if (cuantas != -1) {
                cuantas++;
                palabricas.put(palabra, cuantas);
            } else {
                palabricas.put(palabra, 1);
            }
        }

        System.out.println(palabricas);
    }
    public static void ejercicio9(Scanner sc){
        Map<String,Integer> inventario = new HashMap<>();
        inventario.put("Teclado", 20);
        inventario.put("Ratón", 10);
        try{
            do{
                System.out.println("Productos");
                System.out.println(inventario);
                System.out.print("Introduce el producto que quiera vender: ");
                String vender_producto = sc.nextLine();
                System.out.print("Introduce la cantidad a vender: ");
                int cantidad = sc.nextInt();
                sc.nextLine(); // Limpieza del buffer
                vender(inventario, vender_producto, cantidad);
            } while(true);
        }catch(IllegalArgumentException e){
            System.out.println("El producto no existe o no tiene stock.");
        } catch(IllegalStateException e) {
            System.out.println("No podemos vender esa cantidad.");
        }
    }
    
    public static void vender(Map inventario, String producto, Integer cantidad){
        if(inventario.containsKey(producto) && cantidad > 0){
            Integer stock = (Integer)inventario.get(producto);
            if(cantidad <= stock){
                inventario.replace(producto,stock-cantidad);
            } else {
                throw new IllegalStateException();
            }
        } else {
            throw new IllegalArgumentException(); // si el producto no existe o la cantidad no es positiva.
        }
    }
    
    public static void ejercicio10(Scanner sc){
        Deque<String> clientes = new ArrayDeque<>();
        int opcion;
        int num = 1;
        do{
            System.out.println("1. Llega un cliente");
            System.out.println("2. Atender al siguiente");
            System.out.println("3. Ver quien es el siguiente");
            System.out.println("4. Ver cuantos esperan");
            System.out.println("5. Cerrar la caja");
            System.out.print("Introduce la opcion: ");
            opcion = sc.nextInt();
            
            switch(opcion){
                case 1:
                    clientes.add("Cliente"+num);
                    num++;
                    break;
                case 2:
                    String clienteActual = clientes.removeFirst();
                    System.out.println("Atendiendo al cliente " + clienteActual + "...");
                    break;
                case 3:
                    String siguiente = clientes.getFirst();
                    System.out.println("El siguiente cliente seria " + siguiente);
                    break;
                case 4:
                    System.out.println("EL total de cliente es " + clientes.size());
                    break;
                case 5:
                    for(String cliente: clientes) {
                        System.out.println("Atendiendo al cliente " + cliente + "...");
                    }
                    System.out.println("Adios!");
                    break;
            }
        } while(opcion != 5);
    }
}
