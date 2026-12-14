import java.util.*;

public class Combination_Sum {

    static void solve(int index, int target, int[] arr,
                      List<Integer> temp, List<List<Integer>> ans) {

        // Base condition
        if (index == arr.length) {
            if (target == 0) {
                ans.add(new ArrayList<>(temp));
            }
            return;
        }

        // Pick
        if (arr[index] <= target) {

            temp.add(arr[index]);

            // Same index because repeated selection is allowed
            solve(index, target - arr[index], arr, temp, ans);

            // Backtrack
            temp.remove(temp.size() - 1);
        }

        // Not-Pick: Move to the next index
        solve(index + 1, target, arr, temp, ans);
    }



    public static void main(String[] args) {

        int[] arr = {2, 3, 6, 7};
        int target = 7;

        List<List<Integer>> ans = new ArrayList<>();

        solve(0, target, arr, new ArrayList<>(), ans);

        System.out.println(ans);

        // Output: [[2, 2, 3], [7]]
    }
}