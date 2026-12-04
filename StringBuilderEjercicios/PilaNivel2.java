package StringBuilderEjercicios;
import java.util.ArrayDeque;
import java.util.Deque;


class PilaNivel2 {
    public static void main(String[] args) {
        Deque<Integer> pila = new ArrayDeque<>();
        StringBuilder indices = new StringBuilder();
        String secuencia = "(a(ba(bc()ff))c)";
        

        for(int i = 0; i < secuencia.length(); i++){
            if(secuencia.charAt(i) == '('){
                pila.push(i);
            }else if(secuencia.charAt(i) == ')'){
                if(pila.isEmpty()){
                    System.out.println("No hay apertura para el cierre en la posicion: " +i);
                    return;
                }
                int inicio = pila.pop();
                int fin = i;
                String subPalabra = secuencia.substring(inicio, fin + 1);
                
                indices.append('(').append(inicio).append(',').append(fin).append(')').append(" -> ").append(subPalabra).append('\n');
                
            }
        }
        if(!pila.isEmpty()){
            while(!pila.isEmpty()){
                System.out.println("Abertura sin cierre en el indice: " + pila.pop());
            }
            return;
        }
        System.out.println(indices.toString());
    }
}