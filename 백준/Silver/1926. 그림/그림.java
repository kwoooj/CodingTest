//8:21
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        //그림 개수 (1로 연결된 것)
        //가장 넓은 그림 넓이 (그림에 포함된 1 개수)
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        
        int num = 0; //그림수
        int mx = 0; //Max 넓이
        
        int[][] board = new int[n][m];
        for(int i = 0; i<n; i++) {
            st = new StringTokenizer(br.readLine());//생성자 필요한가? 덮어쓰는 건데?
            for(int j=0; j<m; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        
        int[] dx = {0, 0, -1, 1}; //상하좌우
        int[] dy = {-1, 1, 0, 0};
        
        boolean[][] vis = new boolean[n][m];
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (board[i][j] == 0 || vis[i][j]) continue;
                num++; //방문 안 한 그림 처음 나올 때
                int area = 0; //지금 방문한 그림 너비
                ArrayDeque<int[]> q = new ArrayDeque<>(); //**x, y 위치를 담음
                vis[i][j] = true; //방문처리
                q.offer(new int[]{i, j}); //q 삽입
                while (!q.isEmpty()) { //그림연결되는것다담고없어질때까지
                    int[] cur = q.poll();
                    area++; //빼면 초기그림시작부터 세니까 0부터 시작하는 것.
                    for (int dir = 0; dir < 4; dir++) {
                        int nx = cur[0] + dx[dir];
                        int ny = cur[1] + dy[dir];
                        if (nx < 0 || nx >= n || ny < 0 || ny >= m) continue; //도화지 벗어남
                        if (vis[nx][ny] || board[nx][ny] == 0) continue; //이미 방문했거나, 그림 안 그려짐
                        vis[nx][ny] = true;
                        q.offer(new int[]{nx, ny});
                    }
                }
                mx = Math.max(mx, area);
            }
        }
        System.out.println(num + "\n" + mx);
        
        
    }
}