class Solution {
    public int rob(int[] nums) {
        if(nums.length==1) return nums[0];
        int[] arr=new int[nums.length];
        arr[0] = nums[0];

      arr[1] = Math.max(nums[0], nums[1]);

for (int i = 2; i < nums.length; i++) {
    int rob = nums[i] + arr[i - 2];
    int skip = arr[i - 1];

    arr[i] = Math.max(rob, skip);
}

return arr[nums.length - 1];
    }
}