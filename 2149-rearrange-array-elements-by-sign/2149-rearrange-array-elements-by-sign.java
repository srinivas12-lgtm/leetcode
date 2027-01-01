class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] num=new int[nums.length];
        int p=0,n=1;
        int i=0;
        while(i<nums.length){
            if(nums[i]>0){
                num[p]=nums[i];
                p+=2;

            }
            else{
                num[n]=nums[i];
                n+=2;
            }
            i++;           
        }
        return num;
    }
}