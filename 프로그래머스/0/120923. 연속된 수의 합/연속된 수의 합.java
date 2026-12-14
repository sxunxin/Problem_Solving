class Solution {
    public int[] solution(int num, int total) {
        int idx = (total - ((num - 1) * num / 2)) / num;
        int[] answer = new int[num];
        
        for (int i = 0; i < num; i++) {
            answer[i] = idx + i;
        }
        
        return answer;
    }
}
