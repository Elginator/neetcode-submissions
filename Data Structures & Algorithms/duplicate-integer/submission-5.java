/*
Pattern: Arrays & Hashing
Date: 2026-12-18
Why: Brute force compares every pair in O(n^2). Using a HashSet * lets us check if we've seen a number in O(1), bringing total time to O(n).
*/

class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> exists = new HashSet();
        for (int i = 0; i < nums.length; i++) {
            
            if (exists.contains(nums[i])) return true;
            exists.add(nums[i]);
            
            }
            return false;
        }
}
        
