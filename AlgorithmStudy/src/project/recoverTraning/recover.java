package project.recoverTraning;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class recover {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int a = Integer.parseInt(st.nextToken());

        System.out.println(examSum(a));
    }

    static int examSum(int n) {

        if (n == 1)
            return 1;

        return n + examSum(n-1);
    }
}
