class Solution {
    public boolean checkInclusion(String s1, String s2) {

        if(s1.length()>s2.length()){
            return false;
        }

        int[] s1Freq= new int[26];
        int[] windFreq= new int[26];

        for(char c: s1.toCharArray()){
            s1Freq[c-'a']++;
        }

        int left=0;

        for(int right=0;right<s2.length();right++){
            windFreq[s2.charAt(right)-'a']++;

            if(right-left+1>s1.length()){
                windFreq[s2.charAt(left)-'a']--;
                left++;
            }

            if(Arrays.equals(s1Freq,windFreq)){
                return true;
            }


        }
        
        return false;
    }
}
