/*
Contains Duplicates
Easy
Array
Hash map
Given an integer array nums, the task is to determine if there are any duplicate elements within the array. Return true if any value appears at least twice in the array, otherwise return false if every element is unique.

Example 1:

Input: nums = [2,5,6,2]
Output: true
Explanation: The element 2 occurs at indices 0 and 3.
Example 2:

Input: nums = [4,7,9,1]
Output: false
Explanation: All elements are distinct.
Example 3:

Input: nums = [8,8,8,5,5,7,5,3,7,3]
Output: true
Constraints

1 <= nums.length <= 10^5
-10^9 <= nums[i] <= 10^9
*/


import java.util.HashSet;
import java.util.Set;

class Solution {
    public boolean checkForDuplicates(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (!seen.add(num)) {
                return true;
            }
        }
        return false;
    }
}