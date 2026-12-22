import java.util.*;

class Solution {
    public int[] smallestRange(List<List<Integer>> nums) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);

        int max = Integer.MIN_VALUE;
        for (int i = 0; i < nums.size(); i++) {
            int val = nums.get(i).get(0);
            pq.offer(new int[]{val, i, 0});
            max = Math.max(max, val);
        }
        int start = 0, end = Integer.MAX_VALUE;
        while (true) {
            int[] cur = pq.poll();
            int min = cur[0], listIdx = cur[1], elemIdx = cur[2];
            if ((long) max - min < (long) end - start) {
                start = min;
                end = max; }
            if (elemIdx + 1 == nums.get(listIdx).size()) {
                break; }
            int next = nums.get(listIdx).get(elemIdx + 1);
            pq.offer(new int[]{next, listIdx, elemIdx + 1});
            max = Math.max(max, next);
        }
        return new int[]{start, end};}}