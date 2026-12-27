class Solution {
    public boolean isAnagram(String s, String t) {
       

        //edge cases
        if (s == null || t == null || s.length() != t.length())
            return false;

        //array of alphabets
        int[] aplha = new int[26];
        for (int i=0 ; i<s.length() ; i++){
            aplha[s.charAt(i)-'a']++;
            aplha[t.charAt(i)-'a']--;
        }
        for (int i=0 ; i<26 ; i++){
            if (aplha[i]!=0) return false;
        }

        return true;
    }
}
