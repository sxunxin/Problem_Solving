class Solution {
    public String solution(String letter) {
        String[] morse = new String[]{".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};
        
        StringBuilder sb = new StringBuilder();
        
        for (String s : letter.split(" ")) {
            for (int i = 0; i < 26; i++) {
                if (s.equals(morse[i])) {
                    sb.append((char) ('a' + i));
                    break;
                }
            }
        }
        
        return sb.toString();
    }
}