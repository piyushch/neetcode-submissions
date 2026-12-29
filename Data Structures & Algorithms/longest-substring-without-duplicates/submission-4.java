class Solution {
    public int lengthOfLongestSubstring(String s) {
    Set<Character> set=new HashSet<>();
    int l=0,r=0;
    int max=0;
    char[] sChar=s.toCharArray();
    while (r<sChar.length){
        while (l<r && set.contains(sChar[r])) {
            set.remove(sChar[l]);
            l++;
        }
    set.add(sChar[r]);
    
    r++;
    max = Math.max(max,set.size());
    }
    return max ;
}
}
