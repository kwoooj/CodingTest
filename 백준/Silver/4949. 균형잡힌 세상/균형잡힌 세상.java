import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        while (true) {
            String sen = br.readLine();
            if (sen == null || sen.equals(".")) break; //무한루프 탈출 조건

            ArrayDeque<Character> stack = new ArrayDeque<>();
            boolean isBal = true;

            for (int i = 0; i < sen.length(); i++) {
                char c = sen.charAt(i);
                if (c == '.') break;

                if (c == '(' || c == '[') {
                    stack.push(c);
                } else if (c == ')') {
                    if (stack.isEmpty() || stack.peek() != '(') {
                        isBal = false;
                        break;
                    }
                    stack.pop();
                } else if (c == ']') {
                    if (stack.isEmpty() || stack.peek() != '[') {
                        isBal = false;
                        break;
                    }
                    stack.pop();
                }
            }

            if (!stack.isEmpty()) isBal = false;
            sb.append(isBal ? "yes\n" : "no\n");
        }

        System.out.print(sb);
    }
}