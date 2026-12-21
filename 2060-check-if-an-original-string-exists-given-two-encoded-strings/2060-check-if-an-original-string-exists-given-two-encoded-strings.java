
import java.util.*;

class Solution {
    private Boolean[][][] memo;
    private String s1, s2;
    private int n, m;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;

        n = s1.length();
        m = s2.length();

        memo = new Boolean[n + 1][m + 1][2001];

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }

        int key = diff + 1000;

        if (memo[i][j][key] != null) {
            return memo[i][j][key];
        }

        boolean ans = false;

        // Process digits in s1
        int num = 0;

        for (int p = i; p < Math.min(i + 3, n); p++) {
            char c = s1.charAt(p);

            if (!Character.isDigit(c)) {
                break;
            }

            num = num * 10 + (c - '0');

            if (dfs(p + 1, j, diff + num)) {
                return memo[i][j][key] = true;
            }
        }

        // Process digits in s2
        num = 0;

        for (int p = j; p < Math.min(j + 3, m); p++) {
            char c = s2.charAt(p);

            if (!Character.isDigit(c)) {
                break;
            }

            num = num * 10 + (c - '0');

            if (dfs(i, p + 1, diff - num)) {
                return memo[i][j][key] = true;
            }
        }

        // Match letters when both sides are aligned
        if (diff == 0 && i < n && j < m &&
            Character.isLetter(s1.charAt(i)) &&
            Character.isLetter(s2.charAt(j)) &&
            s1.charAt(i) == s2.charAt(j)) {

            ans = dfs(i + 1, j + 1, 0);
        }

        // Consume a letter from s2 if s1 has extra characters
        if (diff > 0 && j < m &&
            Character.isLetter(s2.charAt(j))) {

            ans |= dfs(i, j + 1, diff - 1);
        }

        // Consume a letter from s1 if s2 has extra characters
        if (diff < 0 && i < n &&
            Character.isLetter(s1.charAt(i))) {

            ans |= dfs(i + 1, j, diff + 1);
        }

        return memo[i][j][key] = ans;
    }
}
