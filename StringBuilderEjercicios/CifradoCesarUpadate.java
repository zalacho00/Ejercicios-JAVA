package StringBuilderEjercicios;
import java.util.*;

public class CifradoCesarUpadate {
    public static void desplazar(StringBuilder palabra, int des){
        for(int i = 0; i < palabra.length(); i++){
            char current = palabra.charAt(i);
            
            if(current >= 'a' && current <= 'z'){
                palabra.setCharAt(i, (char) ((current - 'a' + des) %26 + 'a'));
            }else if(current >= 'A' && current <= 'Z'){
                palabra.setCharAt(i, (char) ((current - 'A' + des) %26 + 'A'));
            }
        }

        System.out.println("palabra cifrada: "+ palabra.toString());
        decifrarCesar(palabra);
    }

    public static void decifrarCesar(StringBuilder palabra){
        StringBuilder palabraOriginal = new StringBuilder();
        Map<String, Integer> resultados = new HashMap<>();
        palabraOriginal = palabra;
        int valor = 0;
        int maximo = 0;
        
        for(int j = 0; j < 26; j++){
            int desp = j;
            palabra = palabraOriginal;
            for(int i = 0; i < palabra.length(); i++){
            
                char current = palabra.charAt(i);
            
                if(current >= 'a' && current <= 'z'){
                    palabra.setCharAt(i, (char) ((current - 'a' + desp) % 26 + 'a'));
                }else if(current >= 'A' && current <= 'Z'){
                    palabra.setCharAt(i, (char) ((current - 'A' + desp) % 26 + 'A'));
                }
            }

            for(int k = 0; k < palabra.length(); k++){
                    char caracter = palabra.charAt(k);

                    if(caracter == 'e' || caracter == 't' || caracter == 'a' || caracter == 'o' ||
                       caracter == 'E' || caracter == 'T' || caracter == 'A' || caracter == 'O'){
                            valor++;
                    }
            }
            
            if(valor > maximo){
                maximo = valor;
            }
            resultados.put(palabra.toString(), maximo);
            valor = 0;
            maximo = 0;
        }

        List<Map.Entry<String, Integer>> top3 = new ArrayList<>(resultados.entrySet());
        top3.sort(Comparator.comparingInt((Map.Entry<String, Integer> entrada) -> entrada.getValue()).reversed());
        
        for(int i = 0; i < 3; i++){
            System.out.println("Top " + (i+1) + ": " + top3.get(i).getKey() + " con puntaje: " + top3.get(i).getValue());
        }
    }


    public static void main(String[] args) {
        StringBuilder palabra = new StringBuilder("The quick brown fox jumps over the lazy dog");
        int desplazamiento = 3;

        desplazar(palabra, desplazamiento);
        
    }
}
