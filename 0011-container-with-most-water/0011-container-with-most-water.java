class Solution {
    public int maxArea(int[] height) {
        int x=0,y=height.length-1;
        int maxarea=0,area=0;
        while(x<y){
            if(height[x]<height[y]){
                area=(y-x)*height[x];
                x++;
            }
            else{
                area=(y-x)*height[y];
                y--;
            }
            if(area>maxarea) maxarea=area;
        }
        return maxarea;
    }
}