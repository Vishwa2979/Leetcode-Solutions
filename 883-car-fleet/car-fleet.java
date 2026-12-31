class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        double[] t= new double[target];
        for(int i=0;i<position.length;i++){
            t[position[i]] =(double)(target-position[i])/speed[i];
        }
        int ans=0;
        double max=0;
        for(int i=target-1;i>=0;i--){
            if(t[i]>max){
                max=t[i];
                ans++;
            }
        }
        return ans;
    }
}