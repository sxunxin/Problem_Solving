import java.util.*;

class Solution {
    static int[] parent;
    
    public int solution(int n, int[][] costs) {
        int cost = 0;
        parent = new int[n];
        
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        
        Arrays.sort(costs, (x, y) -> x[2] - y[2]);
        
        for (int[] bridge : costs) {
            if (union(bridge[0], bridge[1])) cost += bridge[2];
        }
        
        return cost;
    }
    
    static int find(int x) {
        if (parent[x] == x) return x;
        return parent[x] = find(parent[x]);
    }   
    
    static boolean union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        
        if (rootA == rootB) return false;

        if (rootA < rootB) parent[rootB] = rootA;
        else parent[rootA] = rootB;
        return true;
    
    }
}