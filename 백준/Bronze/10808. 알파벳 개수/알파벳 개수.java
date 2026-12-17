import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String word = br.readLine();
        int[] alpha = new int[26];
        
        for(int i = 0; i<word.length(); i++) { 
            alpha[word.charAt(i) - 'a']++;
        }
        
        for(int i= 0; i<alpha.length; i++) { 
            System.out.print(alpha[i] + " ");
        }
    }
}