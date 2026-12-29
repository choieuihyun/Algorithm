package project.middleTest;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class robot_run_run {
    static int N; // 입력값
    static int M; // 입력값
    static int[][] storage; // 창고
    static int[][] dist; // 거리재기용 격자
    static boolean[][] visited; // 최소니까 갔던곳 체크를 해야햐나
    static ArrayDeque<int[]> queue;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        // 필요한 값들은 채웠는데 Queue가 있어야하지 않나?
        storage = new int[N][M];
        dist = new int[N][M];
        visited = new boolean[N][M];
        queue = new ArrayDeque<>();

        // storage 채웠고
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < M; j++) {
                int index = Integer.parseInt(st.nextToken());
                storage[i][j] = index;

                // 2면 시작지점으로 설정, 1개만 있음.
                if (index == 2) {
                    dist[i][j] = 0;
                    queue.offer(new int[]{i,j});
                }
            }
        }
        bfs();
    }
    static void bfs() {

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        while(!queue.isEmpty()) {
            int[] current = queue.poll();
            int cr = current[0];
            int cc = current[1];

            if (storage[cr][cc] == 3) {
                System.out.println(dist[cr][cc]);
                return;
            }

            for (int i = 0; i < 4; i++) {
                int nr = cr + dr[i];
                int nc = cc + dc[i];

                // 1일때 0색이 가능하고 N-1일때 N탐색이 가능함
                // 아니면 인덱스 밖으로 벗어나버림
                // 아니지 멍청아 다음 인덱스가 nr, nc인 경우니까 가능하지
                if (nr >= 0 && nr < N && nc >= 0 && nc < M
                    && storage[nr][nc] != 0 && visited[nr][nc] == false)
                {
                    dist[nr][nc] = dist[cr][cc] + 1; // dist는 사실상 필요가 없나? 출구를 찾는게 아니라
                    visited[nr][nc] = true;
                    queue.offer(new int[]{nr, nc});
                }
            }
        }

        System.out.println(-1);
    }


}
