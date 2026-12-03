package StringBuilderEjercicios;

public class EnumeracionLetras2 {

    public static void contarLetras(String palabraOriginal){
        StringBuilder palabra = new StringBuilder();

        for(int i = 0; i < palabraOriginal.length();){
            int contador = 0;
            char currentChar = palabraOriginal.charAt(i);

            while(i < palabraOriginal.length() && currentChar == palabraOriginal.charAt(i)){
                contador++;
                i++;
            }
            palabra.append(contador).append(currentChar);
            
        }
        System.out.println(palabra.toString());
    }

    public static void main(String[] args) {
        String palabra = "vallaaas";
        contarLetras(palabra);
        
    }
}
