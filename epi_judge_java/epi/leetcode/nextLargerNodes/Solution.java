package epi.leetcode.nextLargerNodes;

import java.lang.reflect.Array;
import java.util.*;


class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

class Solution {
    public int[] nextLargerNodes(ListNode head) {
        List<Integer> ans = new ArrayList<>();
        int idx = 0;
        var itr = head;
        Deque<int[]> stack = new ArrayDeque<>();
        while (itr != null) {
            var val = itr.val;
            while (!stack.isEmpty() && stack.getLast()[0] < val) {
                int[] removed = stack.removeLast();
                ans.set(removed[1], val);
            }
            stack.addLast(new int[]{val, idx});
            ans.add(0);

            idx++;
            itr = itr.next;
        }
        return ans.stream().mapToInt(Integer::intValue).toArray();
    }

//    public static void main(String[] args) {
//        Solution s = new Solution();
//        debug(s.nextLargerNode());
//    }

    // ---------- debug ----------
    static final boolean DEBUG = true;

    // debug("dp", dp, "map", map) -> [L42] dp [1, 2, 3] map {a=1}
    static void debug(Object... args) {
        if (!DEBUG) return;
        //noinspection DataFlowIssue
        int line = StackWalker.getInstance()
                .walk(f -> f.skip(1).findFirst().map(StackWalker.StackFrame::getLineNumber).orElse(-1));
        StringBuilder sb = new StringBuilder("[L").append(line).append("]");
        for (Object a : args) sb.append(' ').append(fmt(a, false));
        System.err.println(sb);
    }

    private static String fmt(Object o, boolean nested) {
        return switch (o) {
            case null -> "null";
            case String str -> nested ? "\"" + str + "\"" : str;
            case Character c -> nested ? "'" + c + "'" : String.valueOf(c);
            case Map<?, ?> m -> {
                StringJoiner sj = new StringJoiner(", ", "{", "}");
                for (Map.Entry<?, ?> e : m.entrySet())
                    sj.add(fmt(e.getKey(), true) + "=" + fmt(e.getValue(), true));
                yield sj.toString();
            }
            case Iterable<?> it -> {
                StringJoiner sj = new StringJoiner(", ", "[", "]");
                for (Object x : it) sj.add(fmt(x, true));
                yield sj.toString();
            }
            case Object arr when arr.getClass().isArray() -> {
                int n = Array.getLength(arr);
                boolean grid = n > 0 && arr.getClass().getComponentType().isArray();
                StringJoiner sj = grid ? new StringJoiner(",\n  ", "[\n  ", "\n]") : new StringJoiner(", ", "[", "]");
                for (int i = 0; i < n; i++) sj.add(fmt(Array.get(arr, i), true));
                yield sj.toString();
            }
            default -> String.valueOf(o);
        };
    }

    // ---------- helpers ----------
    static final Random random = new Random();
    static final int mod = 1_000_000_007;

    static void ruffleSort(int[] a) {
        int n = a.length;//shuffle, then sort
        for (int i = 0; i < n; i++) {
            int oi = random.nextInt(n), temp = a[oi];
            a[oi] = a[i];
            a[i] = temp;
        }
        Arrays.sort(a);
    }

    static long add(long a, long b) {
        return (a + b) % mod;
    }

    static long sub(long a, long b) {
        return ((a - b) % mod + mod) % mod;
    }

    static long mul(long a, long b) {
        return (a * b) % mod;
    }

    static long exp(long base, long exp) {
        if (exp == 0) return 1;
        long half = exp(base, exp / 2);
        if (exp % 2 == 0) return mul(half, half);
        return mul(half, mul(half, base));
    }

    static long[] factorials = new long[2_000_001];
    static long[] invFactorials = new long[2_000_001];

    static void precompFacts() {
        factorials[0] = invFactorials[0] = 1;
        for (int i = 1; i < factorials.length; i++) factorials[i] = mul(factorials[i - 1], i);
        invFactorials[factorials.length - 1] = exp(factorials[factorials.length - 1], mod - 2);
        for (int i = invFactorials.length - 2; i >= 0; i--)
            invFactorials[i] = mul(invFactorials[i + 1], i + 1);
    }

    static long nCk(int n, int k) {
        return mul(factorials[n], mul(invFactorials[k], invFactorials[n - k]));
    }

    static void sort(int[] a) {
        ArrayList<Integer> l = new ArrayList<>();
        for (int i : a) l.add(i);
        Collections.sort(l);
        for (int i = 0; i < a.length; i++) a[i] = l.get(i);
    }
}