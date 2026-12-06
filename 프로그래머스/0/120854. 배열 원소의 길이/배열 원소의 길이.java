class Solution {
    public int[] solution(String[] strlist) {
        int[] lenArr = new int[strlist.length];
        
        for (int i = 0; i < strlist.length; i++) {
            lenArr[i] = strlist[i].length();
        }
        
        return lenArr;
    }
}