class Solution {
    public int solution(int[][] board) {
        
        int n = board.length;
        int cnt = 0;
        boolean[][] danger = new boolean[n][n];

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == 1) {
                    for (int dr = -1; dr <= 1; dr++) {
                        for (int dc = -1; dc <= 1; dc++) {
                            int nr = r + dr;
                            int nc = c + dc;
                            if (nr < n && nr >= 0 && nc < n && nc >= 0) danger[nr][nc] = true;
                        }
                    }
                }
            }
        }
 
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (!danger[r][c]) cnt++;
            }
        }
        
        return cnt;
    }
}