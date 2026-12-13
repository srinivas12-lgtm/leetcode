class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> num = new HashSet<>();
        for(int i:nums){
            num.add(i);
        }
        if(nums.length!=num.size()){
            return true;
        }
        return false;
    }
}