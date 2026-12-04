import java.util.*;

public class LongestConsecutive {

    static int findLongest(int arr[]) {

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        int longest = 0;

        for (int num : set) {

            // Check if it is the starting number
            if (!set.contains(num - 1)) {

                int count = 1;
                int current = num;

                while (set.contains(current + 1)) {
                    current++;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }

        return longest;
    }

    public static void main(String[] args) {

        int arr[] = {100, 4, 200, 1, 3, 2};

        System.out.println("Longest Consecutive Sequence: "
                + findLongest(arr));
    }
}
