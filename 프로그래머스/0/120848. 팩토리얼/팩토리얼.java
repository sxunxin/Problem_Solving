class Solution {
    public int solution(int n) {
        
        int num = 1;
        int cnt = 0;
        for (int i = 1; i <= 10; i++) {
            num *= i;
            if (num > n) break;
            cnt = i;
        }
        
        return cnt;
    }
}