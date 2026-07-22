import java.util.Scanner;
class Tcs21 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int R = sc.nextInt();
        int end = sc.nextInt();

        long[][] dp = new long[N + 1][R + 1];

        dp[1][1] = 1;

        for (int i = 2; i <= N; i++) {

            long total = 0;

            for (int j = 1; j <= R; j++)
                total += dp[i - 1][j];

            for (int j = 1; j <= R; j++)
                dp[i][j] = total - dp[i - 1][j];
        }

        System.out.println(dp[N][end]);
	}
}
