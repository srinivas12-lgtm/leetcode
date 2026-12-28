class Solution {
    public int[] searchRange(int[] nums, int target) {
        int l=0,h=nums.length-1;
        int[] ans = {-1, -1};
        while(l<=h){
            int mid=l+(h-l)/2;
            if(nums[mid]==target){
                ans[0]=mid;
                h=mid-1;
            }
            else if(nums[mid]>=target){
                h=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        l=0;
        h=nums.length-1;
         while(l<=h){
            int mid=l+(h-l)/2;
            if(nums[mid]==target){
                ans[1]=mid;
                l=mid+1;
            }
            else if(nums[mid]>target){
                h=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        return ans;
    }
}