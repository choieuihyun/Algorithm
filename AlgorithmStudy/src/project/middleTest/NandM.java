package project.middleTest;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;


public class NandM {
    static int N;
    static int M;
    static StringBuilder sb = new StringBuilder();
    static boolean[] visited; // 중복을 제거해야해서 visited가 필요하다?
    static int[] picked;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        
        // 방문한 숫자 기억해야하니까
        visited = new boolean[N];
        // 숫자 뽑아내서 출력해야하니까
        picked = new int[M];

        // 1부터 N까지 자연수 중에서 중복 없이 제거한다.
        backtrack(0, 0);

        System.out.println(sb);
    }

    static void backtrack(int count, int next) {

        // 2개씩 출력하니까 당연히 M 지점에서 끊어줘야함.
        // 지점에 도착하면 StringBuilder에 추가해서 출력해야함
        if (count == M) { 
            for (int i : picked) {
                sb.append(i).append(' ');
            }
            sb.append('\n');
            return;
        }

        for (int i = next; i < N; i++) {
            if (visited[i]) {
                continue;
            }
            visited[i] = true;

            picked[count] = i+1;

            backtrack(count + 1, i+1);

            visited[i] = false;
        }
    }
}
