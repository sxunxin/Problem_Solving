import java.util.*;

class Solution {
    public int solution(int[] array, int height) {
        Arrays.sort(array);

        for (int i = array.length - 1; i >= 0; i--) {
            if (height >= array[i]) return array.length - i - 1;
        }

        return array.length;
    }
}