class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
         HashSet<String> seen = new HashSet<>();
        HashSet<String> ans = new HashSet<>();
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            if (right - left + 1 == 10) {
                String sub = s.substring(left, right + 1);

                if (seen.contains(sub)) {
                    ans.add(sub);
                } else {
                    seen.add(sub);
                }

                left++;
            }
        }

        return new ArrayList<>(ans);
    }
}