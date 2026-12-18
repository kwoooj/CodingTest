import java.io.*;
import java.util.*;

public class Main {
    static int[] deque = new int[20001];
    static int head = 10000;
    static int tail = 10000;
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine());
        for(int i = 0; i<n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String cmd = st.nextToken();
            
            switch (cmd) {
                case "push_front":
                    push_front(Integer.parseInt(st.nextToken()));
                    break;
                case "push_back":
                    push_back(Integer.parseInt(st.nextToken()));
                    break;
                case "pop_front":
                    pop_front();
                    break;    
                case "pop_back":
                    pop_back();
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
    
    static void push_front(int x) {
        deque[--head] = x;
    }
    
    static void push_back(int x) {
        deque[tail++] = x;
    }
    
    static void pop_front() {
        System.out.println(tail-head > 0 ? deque[head++] : -1);
    }
    
    static void pop_back() {
        System.out.println(tail-head > 0 ? deque[--tail] : -1);
    }
    
    static void size() {
        System.out.println(tail-head);
    }
    
    static void empty() {
        System.out.println(tail-head == 0 ? 1 : 0);
    }
    
    static void front() {
        System.out.println(tail-head > 0 ? deque[head] : -1);
    }
    
    static void back() {
        System.out.println(tail-head > 0 ? deque[tail-1] : -1);
    }
}