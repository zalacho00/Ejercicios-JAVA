package StringBuilderEjercicios;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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

    // OPCION 2

    public static String metodo2(StringBuilder palabra, int des){
        for(int i = 0; i < palabra.length(); i++){
            char current = palabra.charAt(i);
            
            if(current >= 'a' && current <= 'z'){
                palabra.setCharAt(i, (char) ((current - 'a' + des) %26 + 'a'));
            }else if(current >= 'A' && current <= 'Z'){
                palabra.setCharAt(i, (char) ((current - 'A' + des) %26 + 'A'));
            }
        }
        System.out.println("palabra cifrada: "+ palabra.toString());
        return palabra.toString();
        
    }

    public static void decifrar2(StringBuilder palabra, int desp){
        StringBuilder palabraCifrada = new StringBuilder(metodo2(palabra, desp));
        StringBuilder construccion = new StringBuilder();
        Pattern p = Pattern.compile("\\s");
        

        for(int j = 0; j < 26; j++){
            int despla = j;
            
            for(int i = 0; i < palabraCifrada.length(); i++){
            
                char current = palabraCifrada.charAt(i);
            
                if(current >= 'a' && current <= 'z'){
                    palabraCifrada.setCharAt(i, (char) ((current - 'a' + despla) % 26 + 'a'));
                }else if(current >= 'A' && current <= 'Z'){
                    palabraCifrada.setCharAt(i, (char) ((current - 'A' + despla) % 26 + 'A'));
                }
            }
            Matcher match = p.matcher(palabraCifrada);
            for(int i = 0; i < palabraCifrada.length();){
                while(i < palabraCifrada.length() && !match.find()){
                    construccion.append(palabraCifrada.charAt(i));
                    i++;
                }

                if(construccion.toString().toLowerCase().equals("the") ||
                  construccion.toString().toLowerCase().equals("over") ||
                  construccion.toString().toLowerCase().equals("and") ||
                  construccion.toString().toLowerCase().equals("what")){

                    System.out.println("la palabra decifrada es: " + palabraCifrada.toString());
                }
                construccion.setLength(0);
            }
        }
    }


    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        StringBuilder palabra = new StringBuilder("The quick brown fox jumps over the lazy dog");
        int desplazamiento = 3;
        
        System.out.println("elije una opcion para hacer el proceso:\n1. busqueda por letra\n2. busqueda por palabra");
        int opcion = scan.nextInt();

        switch(opcion){
            case 1:
                desplazar(palabra, desplazamiento);
                break;

            case 2: 
                decifrar2(palabra, desplazamiento);
                break;

            default:
                System.out.println("Opcion incorrecta. saliendo...");
                scan.close();
                return;
        }
        scan.close();
    }
}
