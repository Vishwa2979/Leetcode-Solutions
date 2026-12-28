class Solution {
    public int[] xorQueries(int[] arr, int[][] queries) {
        for(int i=1;i<arr.length;i++)arr[i]^=arr[i-1];
        int[] r=new int[queries.length];
        for(int i=0;i<queries.length;i++){
            int a=queries[i][0],b=queries[i][1];
            r[i]=a==0?arr[b]:arr[b]^arr[a-1];
        }
        return r;
    }
}