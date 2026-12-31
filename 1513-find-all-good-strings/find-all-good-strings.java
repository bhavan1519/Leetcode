class Solution {
    static final int MOD = 1_000_000_007;
    int[][][][] dp;
    int[] lps;
    String s1,s2,evil;
    int n,m;
    public int findGoodStrings(int n, String s1, String s2, String evil) {
        this.n = n;
        this.s1 = s1;
        this.s2 = s2;
        this.evil = evil;
        m = evil.length();
        buildLPS();
        dp = new int[n][m][2][2];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                for (int a = 0; a < 2; a++) {
                    Arrays.fill(dp[i][j][a], -1);
                }
            }
        }
        return solve(0, 0, 1, 1);
    }
    void buildLPS() {
        lps = new int[m];
        int len = 0;
        int i = 1;
        while (i < m) {
            if (evil.charAt(i) == evil.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
    }
    int nextMatch(int matched, char ch) {
        while (matched > 0 && evil.charAt(matched) != ch) {
            matched = lps[matched - 1];
        }
        if (evil.charAt(matched) == ch) {
            matched++;
        }
        return matched;
    }
    int solve(int pos, int matched, int tightLow, int tightHigh) {
        if (matched == m) {
            return 0;
        }
        if (pos == n) {
            return 1;
        }
        if (dp[pos][matched][tightLow][tightHigh] != -1) {
            return dp[pos][matched][tightLow][tightHigh];
        }
        char low = tightLow == 1 ? s1.charAt(pos) : 'a';
        char high = tightHigh == 1 ? s2.charAt(pos) : 'z';
        long ans = 0;
        for (char ch = low; ch <= high; ch++) {
            int newMatched = nextMatch(matched, ch);
            int newLow = (tightLow == 1 && ch == s1.charAt(pos)) ? 1 : 0;
            int newHigh = (tightHigh == 1 && ch == s2.charAt(pos)) ? 1 : 0;
            ans = (ans + solve(pos + 1, newMatched, newLow, newHigh)) % MOD;
        }
        return dp[pos][matched][tightLow][tightHigh] = (int) ans;
    }
}