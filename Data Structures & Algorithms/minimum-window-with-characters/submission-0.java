class Solution {
    public String minWindow(String s, String t) {

        if(t.length()>s.length()){
            return "";
        }

        int[] windFreq= new int[128];
        int[] targetFreq= new int[128];

        for(int i=0;i<t.length();i++){
            targetFreq[t.charAt(i)]++;
        }

        int left=0;
        int minLen= Integer.MAX_VALUE;
        int matched=0;
        int minStart=0;
        int required=t.length();

        for(int right=0;right<s.length();right++){

            char ch=s.charAt(right);
            windFreq[ch]++;

            if(windFreq[ch]<=targetFreq[ch]){
                matched++;
            }

            while(required==matched){
                
                int windowSize= right-left+1;

                if(windowSize<minLen){
                    minLen=windowSize;
                    minStart=left;
                }

                char leftChar= s.charAt(left);
                windFreq[leftChar]--;
                
                if(windFreq[leftChar]<targetFreq[leftChar]){
                    matched--;
                }
                left++;
            }
        }

        return minLen==Integer.MAX_VALUE?"":s.substring(minStart,minStart+minLen);

    }
}
