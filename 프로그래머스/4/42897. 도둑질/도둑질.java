class Solution {
    public int solution(int[] money) {
        int n = money.length;
        int dp1[] = new int[n];
        int dp2[] = new int[n];
        
        dp1[n - 2] = money[n - 2];
        for (int i = n - 3; i >= 0; i--) {
            dp1[i] = Math.max(dp1[i + 1], money[i] + dp1[i + 2]);
        }
        
        dp2[n - 1] = money[n - 1];
        dp2[n - 2] = Math.max(money[n - 2], money[n - 1]);
        for (int i = n - 3; i >= 1; i--) {
            dp2[i] = Math.max(dp2[i + 1], money[i] + dp2[i + 2]);
        }
        
        return Math.max(dp1[0], dp2[1]);
    }
}
