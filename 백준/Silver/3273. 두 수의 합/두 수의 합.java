import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine());
        int[] arr = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i<n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        int x = Integer.parseInt(br.readLine());
        
        boolean[] yes = new boolean[1000001];
        int ans = 0;
        for(int i = 0; i<n ; i++) {
            int target = x-arr[i];
            if(target >= 1 && target <= 1000000 && yes[target]) {
                ans++;
            }
            yes[arr[i]] = true;
        }
        System.out.println(ans);
    }
}