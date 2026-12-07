package StringBuilderEjercicios;

import java.util.ArrayDeque;
import java.util.Deque;

public class MatryoshkasNivel1 {
    public static void main(String[] args) {
        Deque<Integer> pila = new ArrayDeque<>();
        StringBuilder palabra = new StringBuilder();
        String desorden = "3[ab";
        int num = 0;

        for(int i = 0; i < desorden.length(); i++){
            char actual = desorden.charAt(i);
            
            if(Character.isDigit(actual)){
                num = actual - '0'; // Convert char to int
                

            }else if(actual != ']' && actual != '['){
                palabra.append(actual);
                
            }else if(actual == '['){
                pila.push(num);
                pila.push(palabra.length());
                
            }else if(pila.isEmpty()){
                System.out.println("no hay abertura para el cierre en el indice: " + i);
                return;
            }else if(actual == ']'){
                int inicio = pila.pop();
                int fin = palabra.length();
                num = pila.pop();

                for(int j = 0; j < num - 1; j++){
                    palabra.append(palabra.substring(inicio, fin));
                }
                
            }
        
        }

        if(!pila.isEmpty()){
            while(!pila.isEmpty()){
                System.out.println("hay aberturas sin cierre en el indice: " + pila.pop());
            }
            return;
        }

        System.out.println(palabra.toString());
        
    }
}
