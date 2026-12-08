package StringBuilderEjercicios;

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
    }

    public static void main(String[] args) {
        StringBuilder palabra = new StringBuilder("Hola Mundo");
        int desplazamiento = 777;

        desplazar(palabra, desplazamiento);
        System.out.println(palabra.toString());
    }
}
