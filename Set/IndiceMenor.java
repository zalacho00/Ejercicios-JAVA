package Set;
import java.util.*;


class IndiceMenor {
    public static void main(String[] args) {
        int[] numeros = {1, 3, 5, 7, 9, 11, 13, 15};
        int objetivo = 10;
        int menor = 0;
        Deque<Integer> valores = new ArrayDeque<>();

        for(int i = 0; i < numeros.length; i++){
            int valor = Math.abs(objetivo - numeros[i]);
            if(valor == 0){
                System.out.println(i);
                return;
            }
            if(menor == 0){
                menor = valor;
            }else if(valor < menor){
                menor = valor;
                valores.push(i);
            }
        }
        System.out.println(valores.pop());
    }
}