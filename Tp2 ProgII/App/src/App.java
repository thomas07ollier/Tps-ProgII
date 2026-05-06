import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        int [] usuarios = new int[4];

        usuarios[0] = 1;
        usuarios[1] = 2;
        usuarios[2] = 3;
        usuarios[3] = 4;
        
        usuarios[2] = 8;

        int tamano = usuarios.length;
        int ultimo = usuarios[usuarios.length-1];

        for(int i = 0; i < usuarios.length; i++){
            System.out.println(usuarios[i]);
        }

        
        String[] nombres = {"thomas", "guada", "sol", "alejo"};

            Arrays.sort(nombres);

        //arreglo ordenado 
            System.out.println("ordenados alafabeticamente de manera ascendete");
                for (String nombre : nombres);
                System.out.println("nombre");


          String nombreBuscado = "guada";
       int posicion = Arrays.binarySearch(nombres, nombreBuscado);{
        if (posicion >=0){
            System.out.println("el nombre" + nombreBuscado + "esta en la posicion" + posicion);
        } else {
            System.out.println("no se encontro el nombre");
        }
       }

        ArrayList<String> nombresList = new ArrayList<>();
        //agregar elementos
        nombresList.add("guada");
        nombresList.add("thomas");
        nombresList.add("alejo");
      
        //cambiar el segundo elemento 
        nombresList.set(1, "Mateo");

        //modificar el primero elemento 
            String primero = nombresList.get(0);
        System.out.println("Primer nombre: " + primero);

        //eliminar el ultimo elemneto de la lista 
        nombresList.remove(nombresList.size() - 1);

        List<String> nombre = List.of("Guada", "Thomas", "Alejo");
        System.out.println(nombre);

        // 2. Intentar modificarla (esto lanza excepción)
        try {
            nombre.add("Pedro"); // ❌ No se puede
        } catch (UnsupportedOperationException e) {
            System.out.println("Error: no se puede modificar una lista inmutable");
        }

        // 3. Crear una lista mutable a partir de la inmutable
        LinkedList<String> listaMutable = new LinkedList<>(nombre);

        System.out.println("Lista mutable inicial: " + listaMutable);

        // 4. Insertar elementos (LinkedList es eficiente para esto)
        listaMutable.add(1, "Pedro"); // insertar en el medio
        listaMutable.add(2, "Maria");

        System.out.println("Lista mutable modificada: " + listaMutable);



        // Sección 3: HashSet
        HashSet<String> numeroSet = new HashSet<>();
        numeroSet.add("1");
        numeroSet.add("1");
        numeroSet.add("1"); 

         // 1. Verificar tamaño (size)
        System.out.println("Cantidad de elementos: " + numeroSet.size());
          //va a ser uno solo porque no permite duplicados

        // 2. Verificar si existe un número (contains)
        if (numeroSet.contains("1")) {
            System.out.println("El número 1 existe en el conjunto");

            // 3. Eliminar el número (remove)
            numeroSet.remove("1");
            System.out.println("El número 1 fue eliminado");
        }

        // 4. Imprimir el conjunto
        System.out.println("Contenido del HashSet: " + numeroSet);

        // Sección 4: ArrayDeque
        ArrayDeque<String> deque = new ArrayDeque<>();

        // 1. Agregar elementos al inicio y al final
        deque.addFirst("Juan");   // inicio
        deque.addLast("Ana");     // final
        deque.addFirst("Luis");   // inicio
        deque.addLast("Maria");   // final

        System.out.println("Deque inicial: " + deque);

        // 2. Recuperar y eliminar elementos de los extremos
        String Primero = deque.removeFirst();
        System.out.println("Se eliminó del inicio: " + Primero);

        String Ultimo = deque.removeLast();
        System.out.println("Se eliminó del final: " + Ultimo);

        // Estado final
        System.out.println("Deque final: " + deque);




        //seccion 4 
         // 1. Crear el HashMap (id → nombre)
        HashMap<Integer, String> usuariosHash = new HashMap<>();

        // 2. Agregar elementos (put)
        usuariosHash.put(1, "Juan");
        usuariosHash.put(2, "Ana");
        usuariosHash.put(3, "Luis");

        System.out.println("Mapa inicial: " + usuarios);

        // 3. Recuperar un nombre (get)
        String nombreGet = usuariosHash.get(2);
        System.out.println("Usuario con ID 2: " + nombreGet);

        // 4. Actualizar un nombre (replace)
        usuariosHash.replace(3, "Carlos");
        System.out.println("Después de actualizar ID 3: " + usuariosHash);

        // 5. Eliminar un registro (remove)
        usuariosHash.remove(1);
        System.out.println("Después de eliminar ID 1: " + usuariosHash);
    


        // 1. Crear el TreeMap (id → nombre)
        TreeMap<Integer, String> TREE = new TreeMap<>();

        // 2. Agregar elementos (put)
        TREE.put(3, "Luis");
        TREE.put(1, "Juan");
        TREE.put(2, "Ana");

        System.out.println("Mapa inicial (ordenado): " + TREE);

        // 3. Recuperar un nombre (get)
        String  nombreTREE = TREE.get(2);
        System.out.println("Usuario con ID 2: " + nombreTREE);

        // 4. Actualizar un nombre (replace)
        TREE.replace(3, "Carlos");

        // 5. Eliminar un registro (remove)
        TREE.remove(1);

        System.out.println("Mapa actualizado: " + TREE);

        // 6. Recorrer las claves (keySet)
        System.out.println("Recorriendo claves:");
        for (Integer clave : TREE.keySet()) {
            System.out.println("Clave: " + clave + " → Valor: " + TREE.get(clave));
        }



        //seccion 5

            ArrayList<Empleado> empleados = new ArrayList<>();

        empleados.add(new Empleado("Juan", 30));
        empleados.add(new Empleado("Ana", 25));
        empleados.add(new Empleado("Luis", 35));
        empleados.add(new Empleado("Maria", 28));

        System.out.println("Antes de ordenar:");
        System.out.println(empleados);

        // 2. Ordenar con Collections.sort()
        Collections.sort(empleados);

        System.out.println("Después de ordenar por edad:");
        System.out.println(empleados);

        // Ordenar por nombre usando Comparator
        Collections.sort(empleados, new ComparadorPorNombre());

        System.out.println("Ordenados por nombre:");
        System.out.println(empleados);

    }
    }
        
    




    
        

