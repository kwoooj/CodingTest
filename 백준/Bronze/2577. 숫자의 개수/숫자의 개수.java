import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int a = Integer.parseInt(br.readLine());
        int b = Integer.parseInt(br.readLine());
        int c = Integer.parseInt(br.readLine());
        
        long abc = a * b * c; //100이상 1000이하 1억이 맥시멈
        String s = String.valueOf(abc);
        
        int[] ans = new int[10];
        for(int i = 0; i<s.length(); i++) {
            ans[s.charAt(i)-'0']++;
        }
        
        for(int i = 0; i<10; i++) {
            System.out.println(ans[i]);
        }
    }
}