class Solution {
    public int solution(String my_string) {
        int sum = 0;
        int cur = 0;
        for (char ch : my_string.toCharArray()) {
            if (Character.isDigit(ch)) {
                cur = cur * 10 + ch - '0';
            } else {
                sum += cur;
                cur = 0;
            }
        }
        sum += cur;
        return sum;
    }
}