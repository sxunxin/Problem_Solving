class Solution {
    public int solution(String my_string) {
        String[] arr = my_string.split(" ");
        
        int sum = 0;
        char op = '+';
        
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals("+")) op = '+';
            else if (arr[i].equals("-")) op = '-';
            else if (op == '+') sum += Integer.parseInt(arr[i]);
            else sum -= Integer.parseInt(arr[i]);
        }
        
        return sum;
    }
}