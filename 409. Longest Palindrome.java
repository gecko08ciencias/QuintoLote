//409. Longest Palindrome

class Solution {
    public int longestPalindrome(String s) {
    Map<Character, Integer> mapa = new HashMap<>();
    boolean hayImpar = false;
    int resultado = 0;

    
    for (int i = 0; i < s.length(); i++) {
        char c = s.charAt(i);
        mapa.put(c, mapa.getOrDefault(c, 0) + 1);
    }

    
    for (int conteo : mapa.values()) {
        resultado += conteo - (conteo % 2);
        if (conteo % 2 == 1) {
            hayImpar = true;
        }
    }

    if (hayImpar) {
        resultado++;
    }

    return resultado;
}
}
