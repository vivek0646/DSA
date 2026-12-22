import java.util.*;

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;
    for (int i = 1; i < n; i++)
        for (int[] t : times)
    if (dist[t[0]] !=
    Integer.MAX_VALUE && dist[t[0]] + t[2] < dist[t[1]])
        dist[t[1]] = dist[t[0]] + t[2];

        int max = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) return -1;
            max = Math.max(max, dist[i]);}
        return max;  }}