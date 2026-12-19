class Solution {
    public int countNegatives(int[][] grid) {
        int count=0;
        for(int i=0;i<grid.length;i++){
            int left=0;
            int right=grid[i].length-1;
            int ind=grid[i].length;
            while(left<=right){
                int mid=(left+right)/2;
                
                if(grid[i][mid]>=0){
                    left=mid+1;
                }
                if(grid[i][mid]<0){
                    right=mid-1;
                    ind=mid;
                }                
            }
            count=count+(grid[i].length-ind);            
        }
        return count;
    }
}