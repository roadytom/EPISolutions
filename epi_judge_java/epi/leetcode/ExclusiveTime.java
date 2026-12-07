package epi.leetcode;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

public class ExclusiveTime {
    record Pair<A, B>(@NotNull A first, @NotNull B second) {
    }

    public int[] exclusiveTime(int n, List<String> logs) {
        int[] ans = new int[n];
        Deque<Pair<Integer, Integer>> stack = new ArrayDeque<>();
        for (String log : logs) {
            String[] parts = log.split(":");
            int id = Integer.parseInt(parts[0]);
            boolean isStart = parts[1].equals("start");
            int timestamp = Integer.parseInt(parts[2]);
            if (isStart) {
                stack.addLast(new Pair<>(id, timestamp));
            } else {
                int spendTime = 0;
                while (stack.getLast().first != id) {
                    Pair<Integer, Integer> curr = stack.removeLast();
                    spendTime += curr.second;
                }
                int totalTime = timestamp - stack.removeLast().second + 1;
                ans[id] += totalTime - spendTime;
                stack.addLast(new Pair<>(-1, totalTime));
            }
        }
        return ans;

    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(new ExclusiveTime().exclusiveTime(1, List.of("0:start:0", "0:start:1", "0:start:2", "0:end:3", "0:end:4", "0:end:5"))));
    }
}
