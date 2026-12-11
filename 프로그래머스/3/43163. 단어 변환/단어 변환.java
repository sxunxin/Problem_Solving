import java.util.*;

class Solution {
    public int solution(String begin, String target, String[] words) {
        
        boolean[] visited = new boolean[words.length];
        Queue<Object[]> queue = new LinkedList<>();
        
        queue.add(new Object[]{begin, 0});

        while (!queue.isEmpty()) {
            Object[] cur = queue.poll();
            String word = (String) cur[0];
            int step = (int) cur[1];

            if (word.equals(target)) return step;

            for (int i = 0; i < words.length; i++) {
                if (!visited[i] && isOneDiff(word, words[i])) {
                    visited[i] = true;
                    queue.add(new Object[]{words[i], step + 1});
                }
            }
        }
        
        return 0;
    }

    private boolean isOneDiff(String a, String b) {
        int cnt = 0;
        
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) cnt++;
        }
        
        return cnt == 1 ? true : false;
    }
}