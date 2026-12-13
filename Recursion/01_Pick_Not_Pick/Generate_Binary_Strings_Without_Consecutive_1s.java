import java.util.*;

public class Generate_Binary_Strings_Without_Consecutive_1s {

    public List<String> generateBinaryStrings(int n) {
        List<String> ans = new ArrayList<>();

        solve(n, "", ans);
        return ans;
    }

    private void solve(int n, String temp, List<String> ans) {

        // Base Case
        if (temp.length() == n) {
            ans.add(temp);
            return;
        }

        // Pick
        solve(n, temp + "0", ans);

        //  Non-Pick
        if (temp.isEmpty() || temp.charAt(temp.length() - 1) != '1') {
            solve(n, temp + "1", ans);
        }
    }




    public static void main(String[] args) {

        Generate_Binary_Strings_Without_Consecutive_1s obj =
                new Generate_Binary_Strings_Without_Consecutive_1s();

        int n = 3;

        System.out.println(obj.generateBinaryStrings(n));

        // Output: [000, 001, 010, 100, 101]
    }
}