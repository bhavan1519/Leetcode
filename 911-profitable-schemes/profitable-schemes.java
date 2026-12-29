class Solution {
    public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
        int MOD = 1_000_000_007;
        int[][] dp = new int[n + 1][minProfit + 1];
        dp[0][0] = 1;
        for (int i = 0; i < group.length; i++) {
            int people = group[i];
            int earning = profit[i];
            for (int j = n; j >= people; j--) {
                for (int k = minProfit; k >= 0; k--) {
                    int newProfit = Math.min(minProfit, k + earning);
                    dp[j][newProfit] = (int) ((dp[j][newProfit] + (long) dp[j - people][k]) % MOD);
                }
            }
        }
        int result = 0;
        for (int j = 0; j <= n; j++) {
            result = (int) ((result + (long) dp[j][minProfit]) % MOD);
        }
        return result;
    }
}