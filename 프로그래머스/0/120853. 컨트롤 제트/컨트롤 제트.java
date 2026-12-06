class Solution {
    public int solution(String s) {
        int sum = 0;
        int pre = 0;
        
        for (String st : s.split(" ")) {
            if (st.equals("Z")) sum -= pre;
            else {
                sum += Integer.parseInt(st);
                pre = Integer.parseInt(st);
            }
        }
        
        return sum;
    }
}