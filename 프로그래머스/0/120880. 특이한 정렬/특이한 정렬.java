import java.util.*;

class Solution {
    public int[] solution(int[] numlist, int n) {
        
        Integer[] boxed = new Integer[numlist.length];
        int[] answer = new int[numlist.length];
        
        for (int i = 0; i < numlist.length; i++) {
            boxed[i] = numlist[i];
        }

        Arrays.sort(boxed, (a, b) -> {
            int distA = Math.abs(n - a);
            int distB = Math.abs(n - b);
            
            if (distA != distB) return Integer.compare(distA, distB);
            return Integer.compare(b, a);
        });
        
        for (int i = 0; i < boxed.length; i++) {
            answer[i] = boxed[i];
        }
        
        return answer;
    }
}