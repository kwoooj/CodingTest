import java.io.*;
import java.util.*;

public class Main {
    //배열로 큐 직접구현
    static int[] queue = new int[10000];
    static int head = 0;
    static int tail = 0;
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine());
        for(int i = 0; i<n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String cmd = st.nextToken();
            switch (cmd) {
                case "push":
                    push(Integer.parseInt(st.nextToken()));
                    break;
                case "pop":
                    pop();
                    break;
                case "size":
                    size();
                    break;
                case "empty":
                    empty();
                    break;
                case "front":
                    front();
                    break;
                case "back":
                    back();
                    break;
            }   
        }        
    }
    
    public static void push(int x) {
        queue[tail++] = x;
    }
    
    public static void pop() {
        System.out.println(tail-head != 0 ? queue[head++] : -1);
    }
    
    public static void size() {
        System.out.println(tail-head);
    }
    
    public static void empty() {
        System.out.println(tail-head == 0 ? 1 : 0);
    }
    
    public static void front() {
        System.out.println(tail-head != 0 ? queue[head] : -1);
    }
    
    public static void back() {
        System.out.println(tail-head != 0 ? queue[tail-1] : -1);
    }
}