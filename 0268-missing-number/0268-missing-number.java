class Solution {
    public int missingNumber(int[] nums) {
        int sum=0,nsum=0;
        for(int i=0;i<nums.length;i++){
            sum=sum+i;
            nsum=nsum+nums[i];
        }
        return (sum+nums.length)-nsum;
    }
}