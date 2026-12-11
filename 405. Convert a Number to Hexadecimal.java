//405. Convert a Number to Hexadecimal

class Solution {
    public String toHex(int num) {
        if (num == 0) {
            return "0";
        }

        long n = num;
        if (n < 0) {
            n += 4294967296L;
        }

        StringBuilder resultado = new StringBuilder();

        while (n > 0) {
            int residuo = (int) (n % 16);
            resultado.append(letra(residuo));
            n = n / 16;
        }

        return resultado.reverse().toString();
    }

    private char letra(int valor) {
        switch (valor) {
            case 10: return 'a';
            case 11: return 'b';
            case 12: return 'c';
            case 13: return 'd';
            case 14: return 'e';
            case 15: return 'f';
            default: return (char) (valor + '0');
        }
    }
}
