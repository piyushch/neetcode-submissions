class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        {
        Map<String, List<String>> anaMap = new HashMap<>();
        for (String s:strs) {
            int[] alpha = new int[26];
            for (char c :s.toCharArray()){
                alpha[ c -'a']++;
            }
            StringBuilder key= new StringBuilder();
            for (int i : alpha){
                key.append(i).append("#");
            }
            anaMap.computeIfAbsent(key.toString(),k->new ArrayList<>()).add(s);
        }

        return new ArrayList<>(anaMap.values());
    }
    }
}
