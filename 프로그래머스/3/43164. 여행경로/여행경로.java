import java.util.*;

class Solution {
    private boolean[] used;
    private List<String> path = new ArrayList<>();

    public String[] solution(String[][] tickets) {
        Arrays.sort(tickets, (a, b) -> a[1].compareTo(b[1]));
        used = new boolean[tickets.length];
        
        path.add("ICN");
        dfs("ICN", 0, tickets);
        
        return path.toArray(new String[0]);
    }

    private boolean dfs(String cur, int count, String[][] tickets) {
        if (count == tickets.length) return true;

        for (int i = 0; i < tickets.length; i++) {
            if (!used[i] && tickets[i][0].equals(cur)) {
                used[i] = true;
                path.add(tickets[i][1]);
                
                if (dfs(tickets[i][1], count + 1, tickets)) return true;
                
                used[i] = false;
                path.remove(path.size() - 1);
            }
        }
        return false;
    }
}