class Solution {
    public int solution(String my_string) {
        
        int cnt = 0;
        
        for (char ch : my_string.toCharArray()) {
            if (Character.isDigit(ch)) cnt += ch - '0';
        }
        
        return cnt;
    }
}