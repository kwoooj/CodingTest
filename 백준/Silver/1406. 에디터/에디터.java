import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        LinkedList<Character> list = new LinkedList<Character>();

        String in = br.readLine();
        for(int i = 0; i<in.length(); i++) {
            list.add(in.charAt(i));
        }
        
        ListIterator<Character> it = list.listIterator(list.size());
        
        int m = Integer.parseInt(br.readLine());
        for(int i = 0; i<m; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            char c = st.nextToken().charAt(0);
            
            if (c =='L') {
                if(it.hasPrevious()) it.previous();
            } else if (c == 'D') {
                if(it.hasNext()) it.next();
            } else if (c == 'B') {
                if(it.hasPrevious()) {
                    it.previous();
                    it.remove();
                }
            } else if (c == 'P') { 
                char ad = st.nextToken().charAt(0);
                it.add(ad);
            }
        }
        
        StringBuilder sb = new StringBuilder();
        for(char i : list) {
            sb.append(i);
        }
        
        System.out.println(sb);
    }
}