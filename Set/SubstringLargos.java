package Set;

import java.util.ArrayList;
import java.util.List;

class SubstringLargos {
    public int lengthOfLongestSubstring(String s) {
        List<Integer> lista = new ArrayList<>();
        
        
        for(int i = 0; i < s.length(); i++){
            char current = s.charAt(i);
            int contador = 1;

            for(int j = i + 1 ; j < s.length();){
                if(current != s.charAt(j)){
                    while(j < s.length() && current != s.charAt(j)){
                        contador++;
                        j++;
                    }
                    lista.add(contador);
                    if(current != s.charAt(s.length() - 1)){
                        lista.remove(lista.size() - 1);
                    }
                    
                }else{
                    break;
                }
            }
        }
    
        int val1 = 0;
        for(int i = 0; i < lista.size(); i++){
            int val2 = lista.get(i);
            if(val1 < val2){
                val1 = val2;
            }
        }

        return val1;
    }


    public static void main(String[] args) {
        SubstringLargos substringLargos = new SubstringLargos();
        String s = "pwwkew";
        int resultado = substringLargos.lengthOfLongestSubstring(s);
        if(resultado == 0){
            resultado = 1;
        }
        System.out.println("La longitud de la subcadena más larga es: " + resultado);
    }
}

