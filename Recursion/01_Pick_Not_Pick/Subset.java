
/* 📌Pattern : [Pick and Non Pick] ⭐⭐⭐⭐⭐(Solved many Qs by this pattern)
 TC: O(n × 2ⁿ) ,SC: O(n) (auxiliary)
*/
class Solution {
    public List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        solve(0, nums, temp, ans);

        return ans;
    }

    private void solve(int index, int[] nums,
                       List<Integer> temp,
                       List<List<Integer>> ans) {

        // Base case: All elements have been processed
        if (index == nums.length) {

            // Store a copy to prevent future modifications
            ans.add(new ArrayList<>(temp));
            return;
        }

        // PICK: Include the current element
        temp.add(nums[index]);

        // Explore subsets containing the current element
        solve(index + 1, nums, temp, ans);

        // BACKTRACK: Undo the previous choice
        temp.remove(temp.size() - 1);

        // NOT PICK: Explore subsets without the current element
        solve(index + 1, nums, temp, ans);
    }
}




/*
 * Pattern: Pick / Not Pick
 *
 * 1. Subsets (Power Set)
 * 2. Subsets II
 * 3. Generate All Subsequences
 * 4. Subset Sum I
 * 5. Subsequence with Sum K
 * 6. Count Subsequences with Sum K
 * 7. Combination Sum
 * 8. Combination Sum II
 * 9. Combination Sum III
 * 10. Partition Equal Subset Sum
 * 11. Minimum Subset Sum Difference
 * 12. 0/1 Knapsack
 */
