import java.util.*;

class Solution {
    
    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};
    
    public int solution(int[][] game_board, int[][] table) {
        
        List<List<int[]>> blanks = extract(game_board, 0);
        List<List<int[]>> pieces = extract(table, 1);
        
        boolean[] used = new boolean[pieces.size()];
        int answer = 0;

        for (List<int[]> blank : blanks) {
            for (int i = 0; i < pieces.size(); i++) {
                if (used[i] || blank.size() != pieces.get(i).size()) continue;
                
                List<int[]> piece = pieces.get(i);

                for (int j = 0; j < 4; j++) {
                    if (isSame(blank, piece)) {
                        used[i] = true;
                        answer += blank.size();
                        break;
                    }
                    piece = rotate(piece);
                }
                if (used[i]) break;
            }
        }
        
        return answer;
    }
    
    // game_board와 table에서 빈 공간과 퍼즐 조각을 추출
    private List<List<int[]>> extract(int[][] board, int target) {
        
        int n = board.length;
        List<List<int[]>> result = new ArrayList<>();
        boolean[][] visited = new boolean[n][n];
        
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == target && !visited[r][c]) {
                    List<int[]> cells = new ArrayList<>();
                    Queue<int[]> queue = new LinkedList<>();
                    
                    queue.offer(new int[]{r, c});
                    visited[r][c] = true;
                    
                    while (!queue.isEmpty()) {

                        int[] cur = queue.poll();
                        cells.add(new int[]{cur[0], cur[1]});

                        for (int d = 0; d < 4; d++) {

                            int nx = cur[0] + dx[d];
                            int ny = cur[1] + dy[d];

                            if (nx < 0 || ny < 0 || nx >= n || ny >= n ||
                               visited[nx][ny] || board[nx][ny] != target) continue;

                            visited[nx][ny] = true;
                            queue.offer(new int[]{nx, ny});
                        }
                    }
                    result.add(normalize(cells));
                }
            }
        }
        return result;
    }

    // 좌표 정규화
    private List<int[]> normalize(List<int[]> cells) {
        
        int minR = Integer.MAX_VALUE;
        int minC = Integer.MAX_VALUE;
        
        for (int[] cell : cells) {
            minR = Math.min(minR, cell[0]);
            minC = Math.min(minC, cell[1]);
        }
        
        List<int[]> result = new ArrayList<>();
        
        for (int[] cell : cells) {
            result.add(new int[]{cell[0] - minR, cell[1] - minC});
        }
    
        result.sort((a, b) -> {
            if (a[0] != b[0]) return a[0] - b[0];
            return a[1] - b[1];
        });

        return result;
    }

    // 조각 90도 회전
    private List<int[]> rotate(List<int[]> cells) {
        List<int[]> rotated = new ArrayList<>();
        
        for (int[] cell : cells) {
            int r = cell[0];
            int c = cell[1];
            rotated.add(new int[]{c, -r});
        }
        return normalize(rotated);
    }

    // 같은 모양인지 판단
    private boolean isSame(List<int[]> a, List<int[]> b) {

        if (a.size() != b.size()) return false;
        
        for (int i = 0; i < a.size(); i++) {
            if (a.get(i)[0] != b.get(i)[0] || a.get(i)[1] != b.get(i)[1]) return false;
        }

        return true;
    }
}