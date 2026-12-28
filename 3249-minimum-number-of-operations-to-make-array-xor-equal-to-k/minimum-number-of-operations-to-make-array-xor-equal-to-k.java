class Solution {
    public int minOperations(int[] nums, int k) {
        int temp=0;
        for(int val:nums){
            temp^=val;
        }
        int ans=temp^k;
        return Integer.bitCount(ans);
    }
}