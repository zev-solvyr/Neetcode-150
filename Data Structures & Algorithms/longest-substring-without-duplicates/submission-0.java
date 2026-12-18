class Solution {
    public int lengthOfLongestSubstring(String s) {

        int left=0;
        int right=0;

        Set<Character> seen=new HashSet<>();
        int maxLen=0;

        while(right<s.length()){
            while(seen.contains(s.charAt(right))){
                seen.remove(s.charAt(left));
                left++;
            }

            seen.add(s.charAt(right));
            maxLen= Math.max(maxLen,right-left+1);
            right++;
        }

        return maxLen;
        
    }
}
