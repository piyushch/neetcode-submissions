class Solution {
    public boolean isPalindrome(String s) {
             s=s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
            char[] sarr=s.toCharArray();
            for(int st=0,e=sarr.length-1 ; st<=e ;st++,e--){
                if(sarr[st]!=sarr[e]) return false;
            }
                return true;
    }
}
