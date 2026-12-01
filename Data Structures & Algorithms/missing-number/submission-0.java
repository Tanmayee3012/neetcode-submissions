class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int l = ((2 * n) + 1);
        int[] temp = new int[l];
        for(int i = 0; i < n; i++){
            temp[i] = nums[i];
            temp[i + n] = i;
        }
        temp[l - 1] = n;

        int res = 0;
        for(int tem : temp){
            res ^= tem;
        }
        return res;
    }
}
