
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