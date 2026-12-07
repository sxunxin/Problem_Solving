class Solution {
    public String solution(String s) {
        StringBuilder sb = new StringBuilder();
        int[] arr = new int[26];

        for (char ch : s.toCharArray()) {
            arr[ch - 'a']++;
        }
        
        for (int i = 0; i < 26; i++) {
            if (arr[i] == 1) sb.append((char)('a' + i));
        }
        
        return sb.toString();
    }
}