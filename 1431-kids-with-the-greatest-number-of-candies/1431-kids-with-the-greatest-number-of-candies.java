class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        boolean flag=false;
        List<Boolean> list = new ArrayList<>();
        int max=candies[0];
        for(int j=1;j<candies.length;j++){
            if(max<candies[j]){
                max=candies[j];
            }
        }
        for(int i=0;i<candies.length;i++){
                if(candies[i]+extraCandies>=max){
                    flag=true;
                }
                else{
                    flag=false;
                }
            list.add(flag);
        }
        return list;
    }
}