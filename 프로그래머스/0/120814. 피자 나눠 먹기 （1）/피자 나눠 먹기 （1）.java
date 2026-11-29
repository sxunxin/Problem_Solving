class Solution {
    public int solution(int n) {
        for (int i = 1; i < 16; i++) {
            if (n <= i * 7) return i;
        }
        return -1;
    }
}