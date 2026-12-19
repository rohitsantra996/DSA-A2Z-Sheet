import java.util.*;

public class SubSet_1 {

    static void solve(int index, int sum, int[] nums, ArrayList<Integer> ans) {

        // Base case
        if (index == nums.length) {
            ans.add(sum);
            return;
        }

        // Pick
        solve(index + 1, sum + nums[index], nums, ans);

        // Not Pick
        solve(index + 1, sum, nums, ans);
    }

    public static void main(String[] args) {

        int[] nums = {5, 2, 1};

        ArrayList<Integer> ans = new ArrayList<>();

        solve(0, 0, nums, ans);

        System.out.println(ans);
    }
}