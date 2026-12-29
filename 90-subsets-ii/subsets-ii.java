class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        int total=1<<n;
        Set<List<Integer>> result = new HashSet<>();

        for(int i=0;i<total;i++){
             List<Integer> current= new ArrayList<>();

             for(int j=0;j<n;j++){
                if((i&(1<<j))!=0){
                    current.add(nums[j]);
                }
             }
        result.add(current);
        }
        return new ArrayList<>(result);
    }
}