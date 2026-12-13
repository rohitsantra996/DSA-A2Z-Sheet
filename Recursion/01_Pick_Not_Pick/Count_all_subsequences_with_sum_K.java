import java.util.ArrayList;
import java.util.List;

public class Count_all_subsequences_with_sum_K {

    public int countSubsequenceWithTargetSum(int[] nums, int k) {
        List<Integer> temp = new ArrayList<>();

        return solve(nums, k, 0, 0, temp);
    }

    public int solve(int nums[], int k, int sum, int idx, List<Integer> temp) {

        if (idx == nums.length) {
            if (sum == k) {
                return 1;
            }
            return 0;
        }

        // Pick
        sum += nums[idx];
        temp.add(nums[idx]);

        int left = solve(nums, k, sum, idx+1, temp);

        // Backtrack
        sum -= nums[idx];
        temp.remove(temp.size()-1);

        // Non-pick
        int right = solve(nums, k, sum, idx+1, temp);

        return left + right;
    }




    public static void main(String[] args) {

        int[] nums = {1, 2, 1};
        int k = 2;

        Count_all_subsequences_with_sum_K obj = new Count_all_subsequences_with_sum_K();

        System.out.println(obj.countSubsequenceWithTargetSum(nums, k));
    }
}


// Output : 2 