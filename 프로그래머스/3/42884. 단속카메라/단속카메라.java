import java.util.*;

class Solution {
    public int solution(int[][] routes) {
        int cnt = 0;
        int camera = -30001;

        Arrays.sort(routes, (x, y) -> Integer.compare(x[1], y[1]));
        
        for (int[] route : routes) {
            if (route[0] > camera) {
                cnt++;
                camera = route[1];
            }
        }

        return cnt;
    }
}