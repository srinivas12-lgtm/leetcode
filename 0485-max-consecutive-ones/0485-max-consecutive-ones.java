class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int l=nums.length;
        int count=0,i=0;
         List<Integer> num= new ArrayList<>();
        while(i<l){
            if(nums[i]==1){
                count+=1;
                i=i+1;
               
            }
            else{
                i=i+1;
                num.add(count);
                count=0;
            }   
        }
        num.add(count);
        return Collections.max(num);
        
    }
}