class Solution {
    public int solution(int a, int b) {
        int den = b / gcd(a, b);

        while (den % 2 == 0) den /= 2;
        while (den % 5 == 0) den /= 5;
        
        return den == 1 ? 1 : 2;
    }

    private int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
}