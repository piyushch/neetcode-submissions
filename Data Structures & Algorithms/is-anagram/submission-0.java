class Solution {
    public boolean isAnagram(String s, String t) {
        {
        Map<Character,Integer> dict= new HashMap<>();
        for(int i=0 ; i<s.length();i++){

            dict.put(s.charAt(i),dict.getOrDefault(s.charAt(i),0)+1);
        }
        for(int i=0 ; i<t.length();i++){

            dict.put(t.charAt(i),dict.getOrDefault(t.charAt(i),0)-1);
        }
dict.forEach((character, integer) -> System.out.println( character +" = "+integer));
        
        for (int i : dict.values()){
            if (i!=0){
                return false;
            }
        }
        return true;
    }
    }
}
