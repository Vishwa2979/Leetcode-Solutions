class Solution {
    public boolean hasAllCodes(String s, int k) {
        int n=s.length();
        int need=1<<k;
        HashSet<String> set= new HashSet<>();
        for(int i=k;i<=n;i++){
            set.add(s.substring(i-k,i));
            if(set.size()==need) return true;
        }
        return false;
    }
}