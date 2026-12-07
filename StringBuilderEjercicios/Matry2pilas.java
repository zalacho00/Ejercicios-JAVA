package StringBuilderEjercicios;

import java.util.ArrayDeque;
import java.util.Deque;

public class Matry2pilas {
    public static void main(String[] args) {
        Deque<Integer> secuencia = new ArrayDeque<>();
        Deque<Integer> contador = new ArrayDeque<>();
        StringBuilder respuesta = new StringBuilder();
        String palabra = "3[ab4[cd]e]";
        int num = 0;

        for(int i = 0; i < palabra.length(); i++){
            char current = palabra.charAt(i);

            if(Character.isDigit(current)){
                num = num * 10 + (current - '0');
            }else if(current != '[' && current != ']'){
                respuesta.append(current);
            }else if(current == '['){
                secuencia.push(respuesta.length()); // Guardar la posicion de inicio de la subcadena
                contador.push(num);
                num = 0;
            }else if(current == ']'){
                if(secuencia.isEmpty()){
                    System.out.println("no hay abertura para el cierre del indice: " + i);
                    return;
                }

                int inicio = secuencia.pop(); // Obtener la posicion de inicio de la subcadena
                int fin = respuesta.length(); // respuesta.length() es la posicion de fin de la subcadena
                int n = contador.pop(); // Obtener el numero de repeticiones

                for(int j = 0; j < n - 1; j++){ // Repetir la subcadena n-1 veces
                    for(int k = inicio; k < fin; k++){ // Agregar la subcadena al final de respuesta
                        respuesta.append(respuesta.charAt(k)); // Agregar cada caracter de la subcadena al final de respuesta
                    }
                }
            }
        }

        if(!secuencia.isEmpty()){
            while(!secuencia.isEmpty()){
                System.out.println("No hay cierre para la abertura del indice: " + secuencia.pop());
            }
            return;
        }

        System.out.println(respuesta);
        
    }
}
