class Solution {
    public int findNumbers(int[] nums) {
        int nod=0;
        for(int i : nums){
            int count=0;
            while(i>0){
                i=i/10;
                count+=1;
            }
            if(count%2==0){
                nod+=1;
            }
        }
        return nod;
    }
}