import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        // 입력
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        String[] arr = new String[n];
        for (int i = 0; i < n; i++) arr[i] = br.readLine();
        int k = Integer.parseInt(br.readLine());

        int[] numMods = new int[n];
        int[] shiftMods = new int[n];
    
        for (int i = 0; i < n; i++) {
            int numMod = 0;
            int shiftMod = 1;

            for (int j = 0; j < arr[i].length(); j++) {
                numMod = (numMod * 10 + (arr[i].charAt(j) - '0')) % k;
                shiftMod = shiftMod * 10 % k;
            }
            
            numMods[i] = numMod;
            shiftMods[i] = shiftMod;
        }

        // dp[mask][r] : 가능한 순서의 수
        // mask : 사용한 수 
        // r : 지금 나머지
        long[][] dp = new long[1 << n][k];
        dp[0][0] = 1;

        for (int mask = 0; mask < (1 << n); mask++) {
            for (int r = 0; r < k; r++) {
                for (int i = 0; i < n; i++) {
                    if ((mask & (1 << i)) != 0) continue;
                    
                    int next = mask | (1 << i);
                    int nr = (r * shiftMods[i] + numMods[i]) % k;
                    dp[next][nr] += dp[mask][r];
                }
            }
        }

        // 확률 구하기
        long count = dp[(1 << n) - 1][0];
        long total = 1;
        for (int i = 2; i <= n; i++) total *= i;
        long g = gcd(count, total);
        
        System.out.println((count / g) + "/" + (total / g));
    }

    static long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}