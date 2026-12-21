import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        ArrayDeque<int[]> nge = new ArrayDeque<int[]>();
        StringBuilder sb = new StringBuilder();
        int[] ans = new int[n];
        
        //단조감소스택 (오큰수 나온 것 제거)
        for(int i = 0; i<n; i++) {
            int now = Integer.parseInt(st.nextToken());
            
            while(!nge.isEmpty() && nge.peek()[1] < now) { //오큰수가 없을 때까지 제거
                ans[nge.pop()[0]] = now;
            }
            nge.push(new int[] {i, now}); 
        }
        
        while(!nge.isEmpty()) { //오큰수가 없어서 단조감소 스택에 남은 것
            ans[nge.pop()[0]] = -1;
        }
        
        for(int i = 0; i<n; i++) {
            sb.append(ans[i]+" ");
        }
        System.out.println(sb);
    }
}