//1:38
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        
        ArrayDeque<Integer> dq = new ArrayDeque<Integer>();
        for (int i = 1; i<=n; i++) {
            dq.offerLast(i);
        }
        int m = Integer.parseInt(st.nextToken());
        
        int ans = 0;
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i<m; i++) {
            // 1 2 3 4 5 6 7 8 9 10
            // - / - - - - - - / - - - /
            // - 2 + + + 9 - - - - -
            // - 2 + + + 9 + + + + 5
            // 적은 방향으로 이동하는 것이 좋겠는데 그거 판별 어떻게?
            int target = Integer.parseInt(st.nextToken());
            
            // 1, 2, 3, 4 | 3
            // idx 2
            // 뒤에서 앞으로 옮기는 것도 두번 하면 되네 size-idx번
            int idx = 0;
            for(int x : dq) {
                if(x == target) break;
                idx++; //안 같으면 ++ 근데 같은 경우도 이동은 시켜서 앞에서 빼야 함, 앞에서 빼서 뒤로 옮기는 건 바로 나와서 괜찮지만 target 뒤에서 빼서 앞으로 옮기는 건 한 번 더 해야 됨
            }
            
            int size = dq.size();
            if(idx <= size / 2) {
                for(int r = 0; r < idx; r++) {
                    dq.offerLast(dq.pollFirst());
                    ans++;
                }
            } else {
                for(int r = 0; r < size - idx; r++) {
                    dq.offerFirst(dq.pollLast());
                    ans++;
                }
            }
            dq.pollFirst();      
        }
        System.out.println(ans);
    }
}