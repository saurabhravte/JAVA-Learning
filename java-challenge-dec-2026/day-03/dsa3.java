/*
Color Sort Challenge
Medium
Sorting
Array
Simulation
Two pointers
Given an array nums with n objects colored red, white, or blue, sort them in-place so that objects of the same color are adjacent, with the colors in the order red, white, and blue.

We will use the integers 0, 1, and 2 to represent the color red, white, and blue, respectively.

You must solve this problem without using the library's sort function.

Example 1:

Input: nums = [2,0,2,1,1,0]
Output: [0,0,1,1,2,2]
Example 2:

Input: nums = [2,0,1]
Output: [0,1,2]
Follow up: Could you come up with a one-pass algorithm using only constant extra space?

Constraints

1 <= nums.length <= 300
nums[i] is 0, 1, or 2 for all valid i
*/


class Solution {
    public void sortColors(int[] nums) {
        int low = 0;               // next slot for a 0
        int mid = 0;               // element being examined
        int high = nums.length - 1; // next slot for a 2

        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low, mid);
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } else { // nums[mid] == 2
                swap(nums, mid, high);
                high--;   // do not move mid: the swapped-in value is unchecked
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}