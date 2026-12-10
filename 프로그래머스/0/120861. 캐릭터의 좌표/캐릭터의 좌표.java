class Solution {
    public int[] solution(String[] keyinput, int[] board) {
        int[] player = new int[2];

        for (String str : keyinput) {
            switch (str) {
                case "left" -> player[0]--;
                case "right" -> player[0]++;
                case "up" -> player[1]++;
                case "down" -> player[1]--;
            }

            if (player[0] > board[0] / 2) player[0]--;
            else if (player[0] < board[0] / -2) player[0]++;
            else if (player[1] > board[1] / 2) player[1]--;
            else if (player[1] < board[1] / -2) player[1]++;
        }
        
        return player;
    }
}