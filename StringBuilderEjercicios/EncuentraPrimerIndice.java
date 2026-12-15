package StringBuilderEjercicios;


class EncuentraPrimerIndice {

    public int strStr(String haystack, String needle) {
       StringBuilder palabra = new StringBuilder();
       

       if(!(haystack.length() >= 1 && needle.length() <= Math.pow(10, 4))){
            return -1;
       }
       // tambien pude hacerlo con una subcaena, usando i,j, y recorrer el string, pero opte por el stringBuilder
       for(int j = 0; j < haystack.length(); j++){
            for(int i = j; i < haystack.length();){
                while(i < haystack.length() && palabra.length() <= needle.length()){
                    palabra.append(haystack.charAt(i));
                    i++;
                    if(palabra.toString().matches(needle) && palabra.length() == needle.length()){
                        return j;
                    }
                    
                }
                break;
            }
            palabra.setLength(0);
       }
        
       return -1;
    }


    public static void main(String[] args){
        String haystack = "google";
        String needle = "gl";
        EncuentraPrimerIndice solution = new EncuentraPrimerIndice();
        int result = solution.strStr(haystack, needle);
        System.out.println(result);
    }
}