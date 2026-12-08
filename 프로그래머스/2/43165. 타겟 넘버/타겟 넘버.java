class Solution {
    public int solution(int[] numbers, int target) {
        return dfs(numbers, target, 0, 0);
    }

    private int dfs(int[] numbers, int target, int index, int sum) {
        if (index == numbers.length) return sum == target ? 1 : 0;
    
        int plus = sum + numbers[index];
        int minus = sum - numbers[index];
        
        return dfs(numbers, target, index + 1, plus) 
            + dfs(numbers, target, index + 1, minus);
    }
}