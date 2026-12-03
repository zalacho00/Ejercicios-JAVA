package StringBuilderEjercicios;

import java.util.ArrayDeque;
import java.util.Deque;

public class EjercicioPila {
    public static void main(String[] args) {
        Deque<Character> caracter = new ArrayDeque<>();
        String palabra = "{[()]}";
        boolean esValido = true;

        for(int i = 0; i < palabra.length(); i++){
            char actual = palabra.charAt(i);
            if(actual == '(' || actual == '{' || actual == '['){
                    caracter.push(actual);

            }else if(actual == ']' || actual == '}' || actual == ')'){
                if(caracter.isEmpty()){
                    esValido = false;
                    break;
                } 
                char c = caracter.pop();
                if(!(c == '[' && actual == ']' ||
                     c == '{' && actual == '}' ||
                     c == '(' && actual == ')')){
                    esValido = false;
                }
             }
        }
        if(esValido && caracter.isEmpty()){
            System.out.println("valido");
        }else{
            System.out.println("invalido");
        }
    }
}
