class Solution {
    public int lengthOfLongestSubstring(String s) {
    Map<Character,Integer> map=new HashMap<>();
    int l=0,r=0;
    int max=0;
    char[] sChar=s.toCharArray();
    while (r<sChar.length){
        if(!map.containsKey(sChar[r])){
            map.put(sChar[r],r);
            
        }else {
//            l=map.get(sChar[r])+1;
            l = Math.max(l, map.get(sChar[r]) + 1);

            map.put(sChar[r],r);
        }
        max=Math.max(r-l+1,max);
        r++;
        
    }
    return max ;
}
}
