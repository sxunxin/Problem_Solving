class Solution {
    public String solution(String polynomial) {
        int num = 0;
        int x = 0;

        for (String s : polynomial.split(" ")) {
            if (s.contains("x")) {
                if (s.length() == 1) x++;
                else x += Integer.parseInt(s.substring(0, s.length() - 1));
            } else if (!s.contains("+")){
                num += Integer.parseInt(s);
            }
        }

        if (num != 0 && x != 0) return (x == 1 ? "" : x ) + "x + " + num;
        else if (x != 0) return (x == 1 ? "" : x ) + "x";
        else return num + "";
    }
}