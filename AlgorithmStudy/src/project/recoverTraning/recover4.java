package project.recoverTraning;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class recover4 {
    static int[] arr;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        arr = new int[N];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        System.out.print(solve(0));
    }

    static int solve(int idx) {

        if (idx == arr.length-1) {

            if (arr[idx] % 2 == 1) {
                return 0;
            } else {
                return arr[idx];
            }

        }
            
        if (arr[idx] % 2 == 1) {
            return solve(idx+1);
        } else {
            return solve(idx+1) + arr[idx];
        }
    }


}
