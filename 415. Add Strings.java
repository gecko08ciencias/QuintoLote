//415. Add Strings

class Solution {
    public String addStrings(String num1, String num2) {
        StringBuilder resultado = new StringBuilder();
        int i = num1.length() - 1;
        int j = num2.length() - 1;
        int acarreo = 0;

        while (i >= 0 || j >= 0 || acarreo > 0) {
            int suma = acarreo;

            if (i >= 0) {
                suma += num1.charAt(i) - '0';
                i--;
            }

            if (j >= 0) {
                suma += num2.charAt(j) - '0';
                j--;
            }

            resultado.append(suma % 10);
            acarreo = suma / 10;
        }

        return resultado.reverse().toString();
    }
}
