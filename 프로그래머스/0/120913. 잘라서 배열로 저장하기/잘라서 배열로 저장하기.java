class Solution {
    public String[] solution(String my_str, int n) {
        int len = (my_str.length() + n - 1) / n;
        String[] arr = new String[len];

        for (int i = 0; i < len; i++) {
            arr[i] = my_str.substring(i * n, Math.min(i * n + n, my_str.length()));
        }

        return arr;
    }
}