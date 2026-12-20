import java.util.*;

class Solution {
    public int solution(int[] arrows) {
        int[] dx = {0, 1, 1, 1, 0, -1, -1, -1};
        int[] dy = {1, 1, 0, -1, -1, -1, 0, 1};

        Set<String> visited = new HashSet<>();
        Set<String> edges = new HashSet<>();

        int x = 0;
        int y = 0;
        int answer = 0;
        
        visited.add(x + "," + y);
        
        for (int arrow : arrows) {
            for (int step = 0; step < 2; step++) {
                int nx = x + dx[arrow];
                int ny = y + dy[arrow];

                String point = nx + "," + ny;
                String edge = x + "," + y + "," + nx + "," + ny;
                String reverse = nx + "," + ny + "," + x + "," + y;
                
                if (visited.contains(point) && !edges.contains(edge)) {
                    answer++;
                }

                visited.add(point);
                edges.add(edge);
                edges.add(reverse);
                
                x = nx;
                y = ny;
            }
        }
        return answer;
    }
}