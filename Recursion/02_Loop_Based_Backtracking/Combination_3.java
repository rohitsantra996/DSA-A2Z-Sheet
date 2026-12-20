import java.util.*;

public class Combination_3 {

    public List<List<Integer>> combinationSum3(int k, int n) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        solve(1, k, n, ans, temp);

        return ans;
    }

    private void solve(int start, int sizeOfTheTemp, int target,
                       List<List<Integer>> ans, List<Integer> temp) {

        // Base Case
        if (temp.size() == sizeOfTheTemp) {
            if (target == 0) {
                ans.add(new ArrayList<>(temp));
            }
            return;
        }

        for (int num = start; num <= 9; num++) {

            // Stop unnecessary recursive calls
            if (num > target) {
                break;
            }

            // Choose
            temp.add(num);

            // Explore: use each number only once
            solve(num + 1, sizeOfTheTemp, target - num, ans, temp);

            // Backtrack
            temp.remove(temp.size() - 1);
        }
    }

    public static void main(String[] args) {

        Combination_3 obj = new Combination_3();

        int k = 3;
        int n = 7;

        System.out.println(obj.combinationSum3(k, n));
    }
}