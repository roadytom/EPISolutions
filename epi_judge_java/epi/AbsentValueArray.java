package epi;

import epi.test_framework.EpiTest;
import epi.test_framework.GenericTest;
import epi.test_framework.TestFailure;

import java.util.List;

public class AbsentValueArray {

    public static int findMissingElement(Iterable<Integer> stream) {

        return 0;
    }

    @EpiTest(testDataFile = "absent_value_array.tsv")
    public static void findMissingElementWrapper(List<Integer> stream)
            throws Exception {
        try {
            int res = findMissingElement(stream);
            if (stream.stream().anyMatch(a -> a.equals(res))) {
                throw new TestFailure(res + " appears in stream");
            }
        } catch (IllegalArgumentException e) {
            throw new TestFailure("Unexpected no missing element exception");
        }
    }

    public static void main(String[] args) {
        System.exit(
                GenericTest
                        .runFromAnnotations(args, "AbsentValueArray.java",
                                new Object() {
                                }.getClass().getEnclosingClass())
                        .ordinal());
    }
}
