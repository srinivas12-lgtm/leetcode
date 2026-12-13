class Solution {
    public int[] buildArray(int[] nums) {
       int[] ans=new int[nums.length];
       for(int i=0;i<nums.length;i++){
        if(0 <= nums[i] && nums[i]< nums.length){
            int index=nums[i];
           ans[i]=nums[index];
        }
        else{
            return new int[]{-1};
        }
       }
       return ans;
    }
}