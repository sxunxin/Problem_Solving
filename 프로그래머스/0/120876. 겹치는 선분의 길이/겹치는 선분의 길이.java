class Solution {
    public int solution(int[][] lines) {
        int[] arr = new int[201];
        int cnt = 0;

        for (int[] line : lines) {
            for (int i = line[0]; i < line[1]; i++) {
                arr[i + 100]++;
            }
        }

        for (int i = 0; i < 201; i++) {
            if (arr[i] > 1) cnt++;
        }
        return cnt;
    }
}