import java.util.*;

public class  Letter_Combinations_of_a_Phone_Number {

    public static void main(String[] args) {

        String digits = "34";

        System.out.println(letterCombinations(digits));
    }

    public static List<String> letterCombinations(String digits) {

        List<String> ans = new ArrayList<>();

        if (digits.isEmpty()) {
            return ans;
        }

        String[] mapping = {
            "", "", "abc", "def", "ghi",
            "jkl", "mno", "pqrs", "tuv", "wxyz"
        };

        solve(0, digits, new StringBuilder(), mapping, ans);

        return ans;
    }

    public static void solve(int index, String digits, StringBuilder temp,
                             String[] mapping, List<String> ans) {

        // Base case
        if (index == digits.length()) {
            ans.add(temp.toString());
            return;
        }

        // Get letters corresponding to the current digit
        String letters = mapping[digits.charAt(index) - '0'];

        for (char ch : letters.toCharArray()) {

            // Choose
            temp.append(ch);

            // Explore
            solve(index + 1, digits, temp, mapping, ans);

            // Unchoose (Backtracking)
            temp.deleteCharAt(temp.length() - 1);
        }
    }
}

// Input: "34"
// Output: [dg, dh, di, eg, eh, ei, fg, fh, fi]

// Pattern: Loop-Based Backtracking
// TC: O(n * 4^n)  |  Auxiliary SC: O(n)