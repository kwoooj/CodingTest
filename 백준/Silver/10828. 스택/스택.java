import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine());
        int[] arr = new int[10000];
        int pos = 0; // 현재 원소 개수, push 될 인덱스 위치(비어있음)
        for(int i = 0; i<n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String cmd = st.nextToken();
            if (cmd.equals("push")) {
                arr[pos++] = Integer.parseInt(st.nextToken());
            }
            else if (cmd.equals("pop")) {
                if(pos>0) {
                    System.out.println(arr[--pos]);
                } else System.out.println(-1);
            }
            else if (cmd.equals("size")) {
                System.out.println(pos);
            }
            else if (cmd.equals("empty")) {
                if(pos <= 0) System.out.println(1);
                else System.out.println(0);
            }
            else { // top 
                if(pos <= 0) System.out.println(-1);
                else System.out.println(arr[pos-1]);
            }
        }
    }
}