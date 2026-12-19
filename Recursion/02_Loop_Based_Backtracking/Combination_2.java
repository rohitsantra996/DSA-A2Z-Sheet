package Recursion.02_Loop_Based_Backtracking;

import java.util.*;

public class Combination_2 {

    static void solve(int index, int target, int[] arr,
                      List<Integer> temp,
                      List<List<Integer>> ans) {

        // Base case
        if (target == 0) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        for (int i = index; i < arr.length; i++) {

            // Skip duplicates at the same recursion level
            if (i > index && arr[i] == arr[i - 1]) {
                continue;
            }

            // Stop unnecessary exploration
            if (arr[i] > target) {
                break;
            }

            // Choose
            temp.add(arr[i]);

            // Explore
            solve(i + 1, target - arr[i], arr, temp, ans);

            // Unchoose (Backtracking)
            temp.remove(temp.size() - 1);
        }
    }

    public static void main(String[] args) {

        int[] arr = {1, 1, 1, 2, 2};
        int target = 4;

        Arrays.sort(arr);// important Line if You are given An Sorted array then fine not to write this line , if not sorted array Given then first sort array for duplicate Detection .

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        solve(0, target, arr, temp, ans);

        System.out.println(ans);
    }
}
