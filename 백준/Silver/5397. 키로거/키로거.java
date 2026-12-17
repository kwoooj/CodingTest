import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int tc = Integer.parseInt(br.readLine());
        for(int i = 0; i<tc ; i++) {
            StringBuilder pass = new StringBuilder();
            
            String init = br.readLine();
            LinkedList<Character> list = new LinkedList<Character>();
            ListIterator<Character> it = list.listIterator(); 
            for(int j = 0; j<init.length(); j++) {
                char c = init.charAt(j);
                if(c == '<') {
                    if(it.hasPrevious()) it.previous();
                } else if (c == '>') {
                    if(it.hasNext()) it.next();
                } else if (c == '-') {
                    if(it.hasPrevious()) {
                        it.previous();
                        it.remove(); 
                    }
                } else it.add(c);
            }
            
            for(char p : list) {
                pass.append(p);
            }
            System.out.println(pass);
        }
    }
}
