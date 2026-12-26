import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        long a = Long.parseLong(st.nextToken());
        long b = Long.parseLong(st.nextToken());
        long now = a;
        long best = a;

        while (now + (now & -now) <= b) {
            now += now & -now;

            if (Long.bitCount(now) < Long.bitCount(best)) {
                best = now;
            }
        }

        System.out.println(best);
    }
}