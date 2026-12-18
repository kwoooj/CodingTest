import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine());
        int good = 0;
        for(int i = 0; i<n; i++) {
            String sen = br.readLine();
            ArrayDeque<Character> stack = new ArrayDeque<Character>();
            
            for(int j = 0; j <sen.length(); j++) {
                char c = sen.charAt(j);

                if (!stack.isEmpty() && stack.peek() == c) {
                    stack.pop();
                } else {
                    stack.push(c);
                }
            }
            
            if (stack.isEmpty()) {
                good++;
            }
        }
        System.out.println(good);
    }
}