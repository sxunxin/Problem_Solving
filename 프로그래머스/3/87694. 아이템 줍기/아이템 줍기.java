import java.util.*;

class Solution {
    public int solution(int[][] rectangle, int characterX, int characterY, int itemX, int itemY) {
        int[][] map = new int[101][101];

        for (int[] r : rectangle) {
            int x1 = r[0] * 2, y1 = r[1] * 2, x2 = r[2] * 2, y2 = r[3] * 2;
            
            for (int i = x1; i <= x2; i++) {
                for (int j = y1; j <= y2; j++) map[i][j] = 1;
            }
        }
        
        for (int[] r : rectangle) {
            int x1 = r[0] * 2, y1 = r[1] * 2, x2 = r[2] * 2, y2 = r[3] * 2;
            
            for (int i = x1 + 1; i < x2; i++) {
                for (int j = y1 + 1; j < y2; j++) map[i][j] = 0;
            }
        }

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0 ,-1, 1};
        int[][] dist = new int[map.length][map[0].length];

        Queue<int[]> queue = new LinkedList<>();
        
        int sx = characterX * 2;
        int sy = characterY * 2;
        
        queue.offer(new int[]{sx, sy});
        dist[sx][sy] = 1;

        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            
            if (cur[0] == itemX * 2 && cur[1] == itemY * 2) return dist[cur[0]][cur[1]] / 2;
            
            for (int d = 0; d < 4; d++) {
                int nx = cur[0] + dx[d];
                int ny = cur[1] + dy[d];
                
                if (nx > -1 && nx < 101 && ny > -1 && ny < 101 && map[nx][ny] == 1 && dist[nx][ny] == 0) {
                    dist[nx][ny] = dist[cur[0]][cur[1]] + 1;
                    queue.offer(new int[]{nx, ny});
                }
            }
        }
        return 0;
    }
}