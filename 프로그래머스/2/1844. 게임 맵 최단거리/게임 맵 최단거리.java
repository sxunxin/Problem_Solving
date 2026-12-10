import java.util.*;

class Solution {
    public int solution(int[][] maps) {

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        int n = maps.length;
        int m = maps[0].length;

        int[][] dist = new int[n][m];
        Queue<int[]> queue = new ArrayDeque<>();

        queue.offer(new int[]{0, 0});
        dist[0][0] = 1;

        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int x = cur[0];
            int y = cur[1];

            for (int i = 0; i < 4; i++) {
                int nx = x + dx[i];
                int ny = y + dy[i];

                if (nx >= m || nx < 0 || ny >= n || ny < 0 ||
                        maps[ny][nx] == 0 || dist[ny][nx] != 0) continue;

                dist[ny][nx] = dist[y][x] + 1;
                queue.offer(new int[]{nx, ny});
            }

        }

        return dist[n - 1][m - 1] == 0 ? -1 : dist[n - 1][m - 1];
    }
}