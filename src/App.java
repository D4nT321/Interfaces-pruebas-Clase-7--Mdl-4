@FunctionalInterface
interface Operacion {
    int operar(int a, int b);
}

public class App {
    public static void main(String[] args) throws Exception {
        
        /*Prueba prueba = new Prueba();
        int resultado = prueba.operar(5, 3); //Llamamos a ese metodo
        System.out.println("El resultado de la operacion es: " + resultado); */
 
        Operacion operacion = (a, b) -> a * b;  //Llamando al interfaz -
        //  Esto va ser el metodo operar ya implementado

        // parametros del metodo  - cuerpo
        int resultado = operacion.operar(5, 3); //operar es la implementacion 

/*import java.util.function.Predicate;

// Uso de una expresión lambda para implementar un Predicate
Predicate<Integer> esPar = (numero) -> numero % 2 == 0;

// Verificar si un número es par
System.out.println(esPar.test(4)); // true
System.out.println(esPar.test(7)); // false*/

    }
}
