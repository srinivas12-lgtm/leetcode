/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l=0 , h=n,b=0;
        while(l<=h){
            int mid=l+(h-l)/2;
            boolean v=isBadVersion(mid);
            if(v==false){
                l=mid+1;
            }
            else{
                b=mid;
                h=mid-1;
            }
        }
        return b;
    }
}