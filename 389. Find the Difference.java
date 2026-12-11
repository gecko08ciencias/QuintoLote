//389. Find the Difference
class Solution {
    public char findTheDifference(String s, String t) {
        int a = 0, b = 0, c = 0, d = 0, e = 0, f = 0, g = 0, h = 0, i = 0, j = 0, k = 0, l = 0, m = 0;
        int n = 0, o = 0, p = 0, q = 0, r = 0, sContador = 0, tContador = 0, u = 0, v = 0, w = 0, x = 0, y = 0, z = 0;

        for (int idx = 0; idx < t.length(); idx++) {
            switch (t.charAt(idx)) {
                case 'a': a++; break;
                case 'b': b++; break;
                case 'c': c++; break;
                case 'd': d++; break;
                case 'e': e++; break;
                case 'f': f++; break;
                case 'g': g++; break;
                case 'h': h++; break;
                case 'i': i++; break;
                case 'j': j++; break;
                case 'k': k++; break;
                case 'l': l++; break;
                case 'm': m++; break;
                case 'n': n++; break;
                case 'o': o++; break;
                case 'p': p++; break;
                case 'q': q++; break;
                case 'r': r++; break;
                case 's': sContador++; break; 
                case 't': tContador++; break; 
                case 'u': u++; break;
                case 'v': v++; break;
                case 'w': w++; break;
                case 'x': x++; break;
                case 'y': y++; break;
                case 'z': z++; break;
            }
        }

        for (int idx = 0; idx < s.length(); idx++) {
            switch (s.charAt(idx)) {
                case 'a': a--; break;
                case 'b': b--; break;
                case 'c': c--; break;
                case 'd': d--; break;
                case 'e': e--; break;
                case 'f': f--; break;
                case 'g': g--; break;
                case 'h': h--; break;
                case 'i': i--; break;
                case 'j': j--; break;
                case 'k': k--; break;
                case 'l': l--; break;
                case 'm': m--; break;
                case 'n': n--; break;
                case 'o': o--; break;
                case 'p': p--; break;
                case 'q': q--; break;
                case 'r': r--; break;
                case 's': sContador--; break;
                case 't': tContador--; break;
                case 'u': u--; break;
                case 'v': v--; break;
                case 'w': w--; break;
                case 'x': x--; break;
                case 'y': y--; break;
                case 'z': z--; break;
            }
        }

        if (a == 1) return 'a';
        if (b == 1) return 'b';
        if (c == 1) return 'c';
        if (d == 1) return 'd';
        if (e == 1) return 'e';
        if (f == 1) return 'f';
        if (g == 1) return 'g';
        if (h == 1) return 'h';
        if (i == 1) return 'i';
        if (j == 1) return 'j';
        if (k == 1) return 'k';
        if (l == 1) return 'l';
        if (m == 1) return 'm';
        if (n == 1) return 'n';
        if (o == 1) return 'o';
        if (p == 1) return 'p';
        if (q == 1) return 'q';
        if (r == 1) return 'r';
        if (sContador == 1) return 's';
        if (tContador == 1) return 't';
        if (u == 1) return 'u';
        if (v == 1) return 'v';
        if (w == 1) return 'w';
        if (x == 1) return 'x';
        if (y == 1) return 'y';
        if (z == 1) return 'z';

        return ' ';
    }
}
