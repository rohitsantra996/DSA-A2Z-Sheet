# Striver's A2Z DSA Sheet — Java & Pattern Notes

![Language](https://img.shields.io/badge/Language-Java-orange?style=flat-square)
![Sheet](https://img.shields.io/badge/Sheet-Striver_A2Z_DSA-blue?style=flat-square)
![Goal](https://img.shields.io/badge/Focus-Reusable_Patterns-green?style=flat-square)

> Clean Java solutions organized **topic-wise in folders** and **pattern-wise in this README** for fast interview & exam revision.

---

## Quick Pattern Index

- [Pattern 1: Pick / Not-Pick (Recursion)](#pattern-1-pick--not-pick-recursion)
- [Pattern 2: Loop-Based Backtracking (Duplicates & Permutations)](#pattern-2-loop-based-backtracking-duplicates--permutations)
- [Pattern 3: Two Pointers](#pattern-3-two-pointers)

---

## Topic Progress

| Step | Topic | Folder Link | Status |
| :--- | :--- | :--- | :--- |
| 01 | Arrays | [01_Arrays](./01_Arrays) | Planned |
| 07 | Recursion | [07_Recursion](./07_Recursion) | Planned |
| 08 | Bit Manipulation | [08_Bit_Manipulation](./08_Bit_Manipulation) | Upcoming |

> **Note:** Folder and solution links below are planned paths. They will work once the corresponding files are added to the repository. Topic numbers follow this repository's custom organization.

---

## Pattern 1: Pick / Not-Pick (Recursion)

- **When to use:** Each element has two choices — include it (`pick`) or exclude it (`not-pick`).
- **Core Logic:** Pick → Recurse → Backtrack (remove) → Not-Pick → Recurse.

<details>
<summary><b>Click to view Java Pattern Skeleton</b></summary>

```java
void solve(int idx, int[] nums, List<Integer> curr, List<List<Integer>> ans) {
    if (idx == nums.length) {
        ans.add(new ArrayList<>(curr)); // Save an independent copy
        return;
    }

    // 1. Pick the current element
    curr.add(nums[idx]);
    solve(idx + 1, nums, curr, ans);
    curr.remove(curr.size() - 1); // Undo the choice (backtrack)

    // 2. Not-pick the current element
    solve(idx + 1, nums, curr, ans);
}
```

</details>

| # | Problem | Key Twist / Logic | Time / Auxiliary Space | Solution |
| :--- | :--- | :--- | :--- | :--- |
| 1 | Subsets | At the base case, add a new copy of `curr` to `ans` | `O(N * 2^N)` / `O(N)` | [Subsets.java](./07_Recursion/Subsets.java) |
| 2 | Combination Sum | The same element can be reused, so keep `idx` unchanged on pick | Exponential / `O(N + D)` | [CombinationSum.java](./07_Recursion/CombinationSum.java) |
| 3 | Subset Sum I | Pass a running `sum` instead of maintaining a current list | `O(2^N)` / `O(N)` | [SubsetSumI.java](./07_Recursion/SubsetSumI.java) |

---

## Pattern 2: Loop-Based Backtracking (Duplicates & Permutations)

- **When to use:** Explore multiple choices at each recursion level; for unique subsets or combinations, skip duplicate choices.
- **Core Logic:** Sort the array for duplicate handling, then use a loop with `if (i > start && nums[i] == nums[i - 1]) continue;` to skip duplicates at the same recursion level.
- **Permutation variation:** Use a visited array or swapping instead of restricting choices to indices from `start`.

<details>
<summary><b>Click to view Java Pattern Skeleton (Unique Subsets)</b></summary>

```java
// Sort nums before calling this method.
void solve(int start, int[] nums, List<Integer> curr, List<List<Integer>> ans) {
    ans.add(new ArrayList<>(curr)); // Save the current subset

    for (int i = start; i < nums.length; i++) {
        // Skip duplicates at the same recursion level
        if (i > start && nums[i] == nums[i - 1]) continue;

        curr.add(nums[i]);
        solve(i + 1, nums, curr, ans);
        curr.remove(curr.size() - 1); // Backtrack
    }
}
```

</details>

| # | Problem | Key Twist / Logic | Time / Auxiliary Space | Solution |
| :--- | :--- | :--- | :--- | :--- |
| 1 | Subsets II | Sort the array and skip duplicates at the same recursion level | `O(N * 2^N)` / `O(N)` | [SubsetsII.java](./07_Recursion/SubsetsII.java) |
| 2 | Combination Sum II | Sort, skip duplicates, and break when the candidate exceeds the remaining target | `O(N * 2^N)` / `O(N)` | [CombinationSumII.java](./07_Recursion/CombinationSumII.java) |

---

## Pattern 3: Two Pointers

- **When to use:** Scan sorted arrays or rearrange elements in place while avoiding extra storage.
- **Core Logic:** Move two pointers (`slow` / `fast` or `left` / `right`) according to the condition.

<details>
<summary><b>Click to view Java Pattern Skeleton (In-Place Compaction)</b></summary>

```java
int compactNonZero(int[] nums) {
    int slow = 0;

    for (int fast = 0; fast < nums.length; fast++) {
        if (nums[fast] != 0) {
            nums[slow++] = nums[fast]; // Keep the required element
        }
    }

    return slow; // Length of the compacted prefix
}
```

</details>

| # | Problem | Key Twist / Logic | Time / Auxiliary Space | Solution |
| :--- | :--- | :--- | :--- | :--- |
| 1 | Move Zeroes | Swap each non-zero element into the next position indicated by `slow` | `O(N)` / `O(1)` | [MoveZeroes.java](./01_Arrays/MoveZeroes.java) |
| 2 | Remove Duplicates | In a sorted array, write each new unique element into the next available position | `O(N)` / `O(1)` | [RemoveDuplicates.java](./01_Arrays/RemoveDuplicates.java) |

---

**Complexity notation:** `N` = input length; `D = floor(target / minimum positive candidate)` for Combination Sum. Auxiliary space excludes stored output. Combination Sum's running time depends on the search tree and the size of the generated solutions.
