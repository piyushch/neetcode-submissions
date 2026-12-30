class Solution {
    public int characterReplacement(String s, int k) {
        int l =0 ;
        int maxlen=0 ;
        int maxfreqchar=0;
        int [] freqArr = new int[26];
        for(int r=0 ; r<s.length();r++){
            freqArr[s.charAt(r)-'A']++;
            maxfreqchar=Math.max(maxfreqchar,freqArr[s.charAt(r)-'A']);
            while((r-l+1)-maxfreqchar>k){
                freqArr[s.charAt(l)-'A']--;
                l++;
            }
            maxlen=Math.max(maxlen,(r-l+1));
        }
        return maxlen;
    }
}
