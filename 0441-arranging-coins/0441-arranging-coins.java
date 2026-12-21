class Solution {
    public int arrangeCoins(int n) {
        int max=n,i=1;
        if(n==1) return 1;
       while(i<=n){
            if(i<=max){
                max=max-i; 
                i++;  
            }
            else{
                return i-1;
            }

       }
       return i;






    }
}