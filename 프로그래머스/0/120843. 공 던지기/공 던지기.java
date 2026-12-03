class Solution {
    public int solution(int[] numbers, int k) {
        
        int point = 0;
        for (int i = 1; i < k; i++) {
            if (point + 2 >= numbers.length) point -= numbers.length;
            point += 2;
        }
        
        return numbers[point];
    }
}

