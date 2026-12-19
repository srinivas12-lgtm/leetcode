class Solution {
    public int singleNumber(int[] nums) {
        Set<Integer> s=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            boolean flag=true;
            for(int j=0;j<nums.length;j++){
                if(j!=i){
                    if(nums[i]==nums[j]){
                        flag=false;
                    }
                }
            }
            if(flag==true){
                return nums[i];
            }   
        }
        return nums[0];
    }
}