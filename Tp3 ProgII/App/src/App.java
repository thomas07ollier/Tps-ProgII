import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.IntPredicate;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class App {
        public static void main(String[] args) {
    
       // 1. Predicate: devuelve true si el número es par
        IntPredicate esPar = n -> n % 2 == 0;
        System.out.println(esPar.test(4)); // true
        System.out.println(esPar.test(5)); // false

        // 2. Function: devuelve la longitud de un String
        ToIntFunction<String> longitud = s -> s.length();
        System.out.println(longitud.applyAsInt("Hola")); // 4

        // 3. Consumer: imprime un número
        Consumer<Integer> imprimir = n -> System.out.println("Número: " + n);
        imprimir.accept(10);

        // 4. Supplier: devuelve un número aleatorio
        Supplier<Double> aleatorio = () -> Math.random();
        System.out.println(aleatorio.get());

        List<String> textos = new ArrayList<>();
        textos.add("Hola");
        textos.add("programacion");
        textos.add("interfaces");
        textos.add("funcionales");

        //ordena por longitud con lambda
        textos.sort((a, b) -> a.length() - b.length());
        System.out.println(textos);

        // ejercicio 2
        long total = Stream.of(2, 5, 3, 3, 4, 2, 6)
                .distinct()
                .skip(2)
                .limit(3)
                .count();
        System.out.println("cantidad total: " + total);

        long enteros = Stream.of(2, 3, 4, 6, 5, 7)
                .filter(s -> s > 3)
                .peek(n -> System.out.println("Fluye: " + n))
                .count();

        System.out.println("Total final: " + enteros);
    

    //seccion 3 
    //Transformación con Map
    Stream.of ("juan", "maria", "anna")
    .map(s -> s.toUpperCase())
    .forEach(System.out::println);

      //Map a tipos primitivos
     int suma = Stream.of("Juan", "Maria", "Ana")
                .mapToInt(s -> s.length())
                .sum();

        System.out.println("Suma total de letras: " + suma);

        //aplanamiento con flat map

        List<List<String>> datos = Arrays.asList(
                Arrays.asList("thomas", "guada"),
                Arrays.asList("alejo", "sol"),
                Arrays.asList("jonnas", "esteban"));

        long cantidad = datos.stream()
                .flatMap(l -> l.stream())      // aplana las sublistas
                .filter(n -> n.length() > 4)   // nombres con más de 4 caracteres
                .count();                      // cuenta los resultados

        System.out.println("Cantidad de nombres con más de 4 letras: " + cantidad);

        //ordenacion

        //  Orden natural (alfabético) 
        System.out.println("Orden natural:");
        Stream.of("Juan", "Maria", "Ana", "Sebastian", "Luis")
                .sorted()
                .forEach(System.out::println);

        System.out.println("\nOrden por longitud:");
        Stream.of("Juan", "Maria", "Ana", "Sebastian", "Luis")
                .sorted((a, b) -> a.length() - b.length())
                .forEach(System.out::println);
    


    //seccion 4
    boolean any = Stream.of(2, 5, 7, 3, 6, 2, 3)
                .anyMatch(n -> n > 5);
        System.out.println("anyMatch (n > 5): " + any);

         // todos los números son mayores a 0?
        boolean all = Stream.of(2, 5, 7, 3, 6, 2, 3)
                .allMatch(n -> n > 0);

        System.out.println("allMatch (n > 0): " + all);

        // ningún número es mayor a 10?
        boolean none = Stream.of(2, 5, 7, 3, 6, 2, 3)
                .noneMatch(n -> n > 10);

        System.out.println("noneMatch (n > 10): " + none);



        //busqueda y clase opcional
        Optional<Integer> resultado = Stream.of(1, 3, 5, 8, 9, 10)
                .filter(n -> n % 2 == 0)
                .findFirst();

        if (resultado.isPresent()) {
            System.out.println("Se encontró: " + resultado.get());
        } else {
            System.out.println("No se encontró ningún número par");
        }


        //reduccion
        int sumaTotal = Stream.of(1, 2, 3, 4, 5)
                .reduce((a, b) -> a + b)
                .get();

        System.out.println("Suma total: " + sumaTotal);

        //reduccion a coleccion 
        // ===== 1. Lista con duplicados =====
        List<Integer> numeros = Arrays.asList(1, 2, 2, 3, 4, 4, 5);

        List<Integer> listaLimpia = numeros.stream()
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Lista sin duplicados: " + listaLimpia);


        // ===== 2. Personas a Map =====
        List<persona> personas = Arrays.asList(
                new persona("123", "Juan"),
                new persona("456", "Maria"),
                new persona("789", "Ana")
        );

        Map<String, String> mapa = personas.stream()
                .collect(Collectors.toMap(
                        p -> p.getDni(),
                        p -> p.getNombre()
                ));

        System.out.println("Mapa DNI -> Nombre: " + mapa);
    }


    
}
    

    

    