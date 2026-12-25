import java.util.*;

class Solution {
    public int solution(int[] players, int m, int k) {
        
        Queue<int[]> queue = new ArrayDeque<>();
        int cnt = 0;
        int limit = m;
        
        for (int i = 0; i < players.length; i++) {
            int[] front = queue.peek();
            
            if (front != null && front[0] == i) {
                queue.poll();
                limit -= front[1] * m;
            }
            
            if (players[i] >= limit) {
                int plus = (players[i] - limit + m) / m;
                queue.offer(new int[]{i + k, plus});
                limit += plus * m;
                cnt += plus;
            }
        }
        
        return cnt;
    }
}