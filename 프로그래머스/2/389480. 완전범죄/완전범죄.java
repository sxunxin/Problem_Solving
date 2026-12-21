import java.util.*;

class Solution {
    public int solution(int[][] info, int n, int m) {
        
        int N = info.length;
        int INF = 1_000_000;
        
        int[][] dp = new int[N + 1][m];
        
        for (int[] row : dp) Arrays.fill(row, INF);
        
        dp[0][0] = 0;

        for (int i = 1; i <= N; i++) {
            for (int j = 0; j < m; j++) {
                if (j >= info[i - 1][1]) {
                    dp[i][j] = Math.min(dp[i - 1][j - info[i - 1][1]], 
                                        dp[i - 1][j] + info[i - 1][0]);
                } else {
                    dp[i][j] = dp[i - 1][j] + info[i - 1][0];
                }
            }
        }

        int answer = INF;
        for (int i = 0; i < m; i++) {
            if (dp[N][i] < n) {
                answer = Math.min(answer, dp[N][i]);
            }
        }
        
        return answer == INF ? -1 : answer;
    }
}