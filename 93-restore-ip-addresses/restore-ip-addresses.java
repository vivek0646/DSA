import java.util.*;

class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> res = new ArrayList<>();
        dfs(s, 0, 0, "", res);
        return res;
    }
    void dfs(String s, int i, int p,
     String cur, List<String> res) {
        if (p == 4 && i == s.length()) {
            res.add(cur.substring(1));
        }
        for (int len = 1; len <= 3 && p < 4
         && i + len <= s.length(); len++) {
            String t = s.substring(i, i + len);
            if (t.length() > 1 && t.charAt(0)=='0'
            || Integer.parseInt(t) > 255) {
                continue;
            }
        dfs(s, i + len, p + 1, cur + "." + t, res);
        }
    }
}