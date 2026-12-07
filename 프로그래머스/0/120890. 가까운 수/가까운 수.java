class Solution {
    public int solution(int[] array, int n) {
        int gap = 101;
        int answer = 0;

        for (int num : array) {
            if (Math.abs(n - num) < gap) {
                gap = Math.abs(n - num);
                answer = num;
            } else if (Math.abs(n - num) == gap) {
                answer = Math.min(answer, num);
            }
        }
        
        return answer;
    }
}