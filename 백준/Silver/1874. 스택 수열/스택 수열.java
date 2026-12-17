import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine());

        int num = 1;
        Stack<Integer> seq = new Stack<Integer>();
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i<n; i++) {
            int a =  Integer.parseInt(br.readLine());
            
            while(num <= a) {
                seq.push(num++);
                sb.append("+\n");
            }
            if(seq.isEmpty() || seq.peek() != a) {
                sb.setLength(0);
                System.out.println("NO");
                break;
            }
            seq.pop();
            sb.append("-\n");
        }
        System.out.println(sb);
    }
}