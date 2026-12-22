import java.util.*;

class Solution {
    public int[] findOrder(int n, int[][] pre) {
        List<Integer>[] adj = new ArrayList[n];
        int[] indeg = new int[n];
        for (int i = 0; i < n; i++)
            adj[i] = new ArrayList<>();

        for (int[] p : pre) {
            adj[p[1]].add(p[0]);
            indeg[p[0]]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++)
            if (indeg[i] == 0) q.add(i);

        int[] ans = new int[n];
        int k = 0;
        while (!q.isEmpty()) {
            int u = q.poll();
            ans[k++] = u;
            for (int v : adj[u]) {
                indeg[v]--;
                if (indeg[v] == 0) q.add(v);
            }
        }

        return k == n ? ans : new int[0];
    }
}