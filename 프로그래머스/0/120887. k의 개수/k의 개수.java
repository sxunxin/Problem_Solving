class Solution {
    public int solution(int i, int j, int k) {
        int cnt = 0;
        
        for (int x = i; x <= j; x++) {
            int tmpX = x;
            while (tmpX > 0) {
                if (tmpX % 10 == k) cnt++;
                tmpX /= 10;
            }
        }
        
        return cnt;
    }
}