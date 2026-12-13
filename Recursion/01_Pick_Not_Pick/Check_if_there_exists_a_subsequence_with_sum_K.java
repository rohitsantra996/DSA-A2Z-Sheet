import java.util.ArrayList;
import java.util.List;

public class Check_if_there_exists_a_subsequence_with_sum_K {

    public boolean checkSubsequenceSum(int[] nums, int k) {
        List<Integer> temp = new ArrayList<>();

        if (solve(nums, k, 0, 0, temp)) {
            return true;
        }

        return false;
    }

    public boolean solve(int[] nums, int k, int idx, int sum, List<Integer> temp) {

        if (idx == nums.length) {
            if (sum == k) {
                return true;
            }
            return false;
        }

        // Pick
        sum = sum + nums[idx];
        temp.add(nums[idx]);

        if (solve(nums, k, idx+1, sum, temp)) {
            return true;
        }

        // Backtrack
        temp.remove(temp.size()-1);
        sum -= nums[idx];

        // Non-pick
        if (solve(nums, k, idx+1, sum, temp)) {
            return true;
        }

        return false;
    }




    public static void main(String[] args) {

        int[] nums = {1, 2, 1};
        int k = 2;

        Check_if_there_exists_a_subsequence_with_sum_K obj =
                new Check_if_there_exists_a_subsequence_with_sum_K();

        System.out.println(obj.checkSubsequenceSum(nums, k));

        // Output: true
    }
}
