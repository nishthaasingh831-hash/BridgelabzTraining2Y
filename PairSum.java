
import java.util.*;

public class PairSum {

    static boolean findPair(int arr[], int target) {

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {

            int complement = target - arr[i];

            if (set.contains(complement)) {
                System.out.println("Pair found: " +
                        complement + " and " + arr[i]);
                return true;
            }

            set.add(arr[i]);
        }

        System.out.println("Pair not found");
        return false;
    }

    public static void main(String[] args) {

        int arr[] = {2, 7, 11, 15};

        int target = 9;

        findPair(arr, target);
    }
}
