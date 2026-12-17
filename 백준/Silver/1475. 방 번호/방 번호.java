import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String n = br.readLine();

        int[] cnt = new int[10];
        for(int i=0; i<n.length(); i++) {
            cnt[n.charAt(i) - '0']++;
        }
        
        int ans = (cnt[6] + cnt[9] + 1) / 2;
        for (int d = 0; d < 10; d++) {
            if (d == 6 || d == 9) continue;
            ans = Math.max(ans, cnt[d]); 
        }
        
        System.out.print(ans);
    }
}