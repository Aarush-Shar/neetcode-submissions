class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> unique = new HashSet<>();

        for (Integer num : nums) {
            unique.add(num);
        }

        if (unique.size() < nums.length) {
            return true;
        }

        return false;
    }
}