import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String s = br.readLine();
        String find = br.readLine();
        int sl = s.length(); 
        int fl = find.length();
        
        int ans = 0;
        for(int i = 0; i <sl-fl+1;) {
            if(s.substring(i, i+fl).equals(find)) {
                ans++;
                i += fl;
            } else i++;
        }
        
        System.out.print(ans);
    }
}