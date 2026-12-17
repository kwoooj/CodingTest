import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String[] cro = {"dz=", "c=", "c-", "d-", "lj", "nj", "s=", "z="}; 
        
        String word = br.readLine();
        int ans = 0;
        for(int i = 0; i<word.length();) {
            int step = 1;
            for(String c : cro) {
                if(word.startsWith(c, i)) {
                    step = c.length();
                    break;
                }
            }
            ans++;
            i += step;
        }
        
        System.out.print(ans);     
    }
}