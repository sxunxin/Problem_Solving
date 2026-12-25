import java.util.*;

class Solution {
    public int solution(int[] cards) {
        boolean[] visited = new boolean[cards.length + 1];
        List<Integer> sizes = new ArrayList<>();
        
        for (int i = 1; i <= cards.length; i++) {
            int cnt = 0;
            int nowCards = i;
            
            while(!visited[nowCards]) {
                visited[nowCards] = true;
                nowCards = cards[nowCards - 1];
                cnt++;
            }
            
            sizes.add(cnt);
        }
        
        Collections.sort(sizes);
        return sizes.get(sizes.size() - 1) * sizes.get(sizes.size() - 2);
    }
}
