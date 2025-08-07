import java.util.HashMap;
import java.util.LinkedHashMap;

public class PalindromeBuilder {
    
    public static String buildPalindrome(String str) {

        //Recibe un string el metodo y lo primero que hace es pasar todo a minusculas
        str = str.toLowerCase();

        //Se una un LinkedHashMap para tener cada caracter de la palabra ingresada y su posición
        LinkedHashMap<Character, Integer> charCounts = new LinkedHashMap<>();
        
        // Contar caracteres preservando orden de aparición
        for (char c : str.toCharArray()) {
            charCounts.put(c, charCounts.getOrDefault(c, 0) + 1);
        }
        
        // Verificar posibilidad de palíndromo
        int oddCount = 0;
        Character oddChar = null;
        StringBuilder leftHalf = new StringBuilder();
        
        for (char c : str.toCharArray()) {
            int count = charCounts.get(c);
            if (count == 0) continue;
            
            if (count % 2 != 0) {
                oddCount++;
                oddChar = c;
            }
            
            if (count >= 2) {
                leftHalf.append(c);
                charCounts.put(c, count - 2);
            }
        }
        
        if (oddCount > 1) {
            return "Not Possible";
        }
        
        // Construir palíndromo preservando estructura
        String rightHalf = new StringBuilder(leftHalf).reverse().toString();
        return leftHalf.toString() + (oddChar != null ? oddChar : "") + rightHalf;
    }
    
    public static void main(String[] args) {
        System.out.println(buildPalindrome("anitalavalatina")); // anitalavvvalatina
        System.out.println(buildPalindrome("radar"));          // radar
        System.out.println(buildPalindrome("oso"));          // oso
        System.out.println(buildPalindrome("salas"));       //salas
        System.out.println(buildPalindrome("asdasdasdasdf")); // asdasdfdsadsa
        System.out.println(buildPalindrome("aepriorpio"));    // Not Possible
    }
}