import java.util.Arrays;

class Solution {
    public int solution(int distance, int[] rocks, int n) {
        Arrays.sort(rocks);

        int left = 0;
        int right = 1_000_000_000;
        int answer = 0;

        while (left <= right) {
            
            int mid = left + (right - left) / 2;
            int removed = 0;
            int prev = 0;
            
            for (int rock : rocks) {
                if (rock - prev < mid) removed++;
                else prev = rock;
            }
            
            if (distance - prev < mid) removed++;

            if (removed <= n) {
                answer = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return answer;
    }
}
