import java.util.*;

class Solution {
    public int solution(int N, int number) {
        List<Set<Integer>> dp = new ArrayList<>();
        
        for (int i = 0; i <= 8; i++) {
            dp.add(new HashSet<>());
        }
        
        int repeated = 0;
        for (int k = 1; k <= 8; k++) {
            repeated = repeated * 10 + N;
            dp.get(k).add(repeated);
            
            for (int i = 1; i < k; i++) {
                for (int a : dp.get(i)) {
                    for (int b : dp.get(k - i)) {
                        dp.get(k).add(a + b);
                        dp.get(k).add(a - b);
                        dp.get(k).add(a * b);
                        if (b != 0) dp.get(k).add(a / b);
                    }
                }
            }
            if (dp.get(k).contains(number)) return k;
        }
        return -1;
    }
}