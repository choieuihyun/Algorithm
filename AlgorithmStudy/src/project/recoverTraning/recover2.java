package project.recoverTraning;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class recover2 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());

        System.out.println(digitSum(N));
    }

    static int digitSum(int n) {

        // 10씩 계속 나눗셈 연산해서 바닥까지 갔다가 올라오면서 더하는 것 같은데
        if (n == 0) {
            return 0;
        }
        // 1234를 10으로 나누면 123, 10으로 또 나누면 12, 10으로 또 나누면 1
        // 1234를 10 나머지 연산하면 4,
        return digitSum(n/10) + (n % 10);
    }
}
