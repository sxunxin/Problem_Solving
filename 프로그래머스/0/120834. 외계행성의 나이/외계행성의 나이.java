class Solution {
    public String solution(int age) {
        StringBuilder sb = new StringBuilder();
        
        for (char ch : String.valueOf(age).toCharArray()) {
            sb.append((char)(ch + 49));
        }
        
        return sb.toString();
    }
}