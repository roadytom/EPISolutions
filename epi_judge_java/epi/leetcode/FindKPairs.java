package epi.leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

class FindKPairs {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        int n = nums1.length, m = nums2.length;
        if (n * m < k) {
            throw new RuntimeException("k cannot be more than all permutations");
        }
        int[] idxs = new int[n];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> nums1[a[0]] + nums2[a[1]] - nums1[b[0]] - nums2[b[1]]);
        for (int i = 0; i < n; i++) {
            pq.add(new int[]{i, 0});
        }
        List<List<Integer>> ans = new ArrayList<>();
        while (k > 0) {
            int[] smallest = pq.remove();
            ans.add(List.of(nums1[smallest[0]], nums2[smallest[1]]));
            if (smallest[1] + 1 < m) {
                pq.add(new int[]{smallest[0], smallest[1] + 1});
            }
            k--;
        }
        return ans;
    }
}
