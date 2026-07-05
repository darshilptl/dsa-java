# Arrays — Concept Notes

## What arrays are

A contiguous block of memory storing elements of the same type. Access by index is O(1). Insertion and deletion in the middle is O(n) because elements shift.

---

## Core patterns

### Two Pointer
Use when the array is sorted or when looking for pairs that satisfy a condition. One pointer starts at the left, one at the right, moving inward based on the condition.

When to use — pair sum problems, removing duplicates, container with most water.

```
left = 0, right = n - 1
while left < right:
    check condition
    move left or right accordingly
```

### Sliding Window
Use for subarray problems with a size or sum constraint. Maintain a window that expands to the right and shrinks from the left when the constraint breaks.

When to use — maximum sum subarray of size k, longest substring without repeating characters, minimum window substring.

Fixed window — window size is given. Move both pointers together.
Variable window — expand right always, shrink left when constraint breaks.

### Prefix Sum
Use when the same subarray sum queries are asked repeatedly. Pre-compute cumulative sums once in O(n). Answer each query in O(1).

```
prefix[0] = 0
prefix[i] = prefix[i-1] + nums[i-1]
sum(l, r) = prefix[r+1] - prefix[l]
```

### HashMap for Complement
Use when looking for pairs or checking whether a value exists in previous elements. Store seen values in a map as you iterate. Check complement before storing.

TwoSum is the canonical example — for each number, check if target minus that number already exists.

### Kadane's Algorithm
Use for maximum subarray sum. Track current sum and global maximum. Reset current sum to zero when it goes negative.

```
maxSum = nums[0]
currentSum = nums[0]
for i from 1 to n-1:
    currentSum = max(nums[i], currentSum + nums[i])
    maxSum = max(maxSum, currentSum)
```

### Sorting + Two Pointer
Use when the array is not sorted but the problem needs pair or triplet finding. Sort first O(n log n), then apply two pointer O(n). Total O(n log n).

Three Sum is the canonical example.

---

## Complexity reference

| Operation | Array |
|---|---|
| Access by index | O(1) |
| Search unsorted | O(n) |
| Search sorted (binary) | O(log n) |
| Insert at end | O(1) amortised |
| Insert at position | O(n) |
| Delete at position | O(n) |

---

## Common mistakes

Forgetting to handle empty array edge case. Off-by-one errors in sliding window boundary. Not resetting state between test cases in competitive problems.