class Solution {
public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anaMap = new HashMap<>();
        for (String s : strs) {
            char[] chars=s.toCharArray();
            Arrays.sort(chars);
            anaMap.computeIfAbsent(new String(chars),k-> new ArrayList<String>() ).add(s);
        }
        return new ArrayList<>(anaMap.values());
}
}