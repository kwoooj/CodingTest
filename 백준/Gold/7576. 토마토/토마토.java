//10:31
import java.io.*;
import java.util.*;

public class Main {
    static int[] dx = {0, 0, -1, 1};
    static int[] dy = {-1, 1, 0 , 0};
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int m = Integer.parseInt(st.nextToken());
        int n = Integer.parseInt(st.nextToken());
        
        int anvis = n*m;
        int[][] box = new int[n][m];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++) {
                box[i][j] = Integer.parseInt(st.nextToken());
                
                if(box[i][j] == -1) anvis--;
            }
        }
        
        int[][] dist = new int[n][m];
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                dist[i][j] = -1;
            }
        }
        
        //모든 토마토가 익는 최소 날짜
        //int day = 0;
        // 익었다는 것이 방문표시
        int vis = 0; //다 익지 못하는 경우
        ArrayDeque<int[]> q = new ArrayDeque<int[]>();
        for(int i = 0; i<n; i++) {
            for(int j=0; j<m; j++) {
                if (box[i][j] == 0 || box[i][j] == -1) continue;
                dist[i][j] = 0; //처음부터 익음 그래서 0
                q.offer(new int[] {i, j});
                vis++;
            }
        }
        
        while(!q.isEmpty()) {
            int[] cur = q.poll(); 
                    
            for(int d=0; d<4; d++) {
                int nx = cur[0] + dx[d];
                int ny = cur[1] + dy[d];
                
                if(nx < 0 || ny < 0 || nx >= n || ny >= m) continue;
                if(box[nx][ny] == 1 || box[nx][ny] == -1) continue;
                        
                box[nx][ny] = 1;
                dist[nx][ny] = dist[cur[0]][cur[1]] + 1; //이전 가중치 + 1
                q.offer(new int[] {nx, ny});
                vis++; // -1은 q에 못들어가니까 전체 개수랑 방문한 수 달라짐
            }
            
            //day++;// 4방향 한 번에 돌고, 근데 동시 확산은 안 되잖아
        }
        
        int ans = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (box[i][j] == 0) { //안 익은 게 남아있음
                    System.out.println(-1);
                    return; // 끝내버리기!!
                }
                ans = Math.max(ans, dist[i][j]);
            }
        }    
        System.out.println(ans);
        
    }
}