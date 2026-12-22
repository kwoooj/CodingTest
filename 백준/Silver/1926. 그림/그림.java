//방문했거나 안그려져있으면 넘어가
//그림 그려져있고 방문 안 함 -> 큐 만들어서 연결된그림다 넣고, 방문처리하고, q에 시작그림 넣어, 그리고 이 그림의 너비가될 변수 초기화 0으로, 방문 안 한 그림 나왔으므로 개수 ++
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        
        int num = 0; 
        int max = 0;
        
        int[][] board = new int[n][m];
        for(int i = 0; i<n; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j<m; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        
        int[] dx = {0, 0, -1, 1};
        int[] dy = {-1, 1, 0, 0};
        
        boolean[][] vis = new boolean[n][m]; //기본 false
        
        for(int i = 0; i<n; i++) {
            for(int j = 0; j<m; j++) {
                if(board[i][j] == 0 || vis[i][j]) continue; //그림이 안그려졌거나 이미 방문한 그림이면 PASS
                //그림그려져있고방문도 안했어
                num++;
                ArrayDeque<int[]> q = new ArrayDeque<int[]>();
                vis[i][j] = true;
                q.offer(new int[] {i, j});
                
                int area = 0; // 현 방문 그림의 너비
                while(!q.isEmpty()) {
                    //q.poll();
                    int[] cur = q.poll();
                    area++;
                    for(int d = 0; d<4; d++) {
                        int nx = cur[0] + dx[d];
                        int ny = cur[1] + dy[d];
                        
                        if (nx < 0 || ny < 0 || nx >= n || ny >= m) continue;
                        if (vis[nx][ny] || board[nx][ny] == 0) continue;
                        //* 방문처리하고 넣어라
                        vis[nx][ny]=true;
                        q.offer(new int[] {nx, ny});
                    }
                }
                max = Math.max(max, area);
            }
        }
        System.out.println(num +"\n" +max);
    }
}