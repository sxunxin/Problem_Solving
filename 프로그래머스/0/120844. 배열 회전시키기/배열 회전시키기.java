class Solution {
    public int[] solution(int[] numbers, String direction) {
        
        int n = numbers.length;
        int[] arr = new int[n];
        
        if (direction.equals("left")) {
            for (int i = 0; i < n; i++) {
                arr[(i - 1 + n) % n] = numbers[i];
            }

        } else {
            for (int i = 0; i < n; i++) {
                arr[(i + 1) % n] = numbers[i];
            }
        }
        
        return arr;
    }
}