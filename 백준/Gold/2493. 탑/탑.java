import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
       
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        ArrayDeque<int[]> top = new ArrayDeque<int[]>();
        StringBuilder sb = new StringBuilder();
        for(int i = 1; i<=n; i++) { // n이 1~500,000 top 번호는 1부터 시작
            int h = Integer.parseInt(st.nextToken());

            while (!top.isEmpty() && top.peek()[1] < h) { //큰수부터 내림차순으로 stack 구성(내 앞의 작은 탑은 제거)
                top.pop();
            }
            
            if (top.isEmpty()) { //나보다 큰 탑이 앞에 없을 때
                sb.append("0 ");
            } else {
                sb.append(top.peek()[0]).append(' ');
            }

            top.push(new int[]{i, h});//현재 탑은 다음 탑의 비교 대상으로 넣음
        }
        System.out.println(sb);

    }
}