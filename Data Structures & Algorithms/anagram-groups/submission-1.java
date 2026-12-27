class Solution {
       public List<List<String>> groupAnagrams(String[] strs) {
        //edge cases

        if(strs.length<=1){
            return Arrays.asList(Arrays.asList(strs));
        }
 
        Map<String,List<String>> anaMap=new HashMap<>();
        for(String s : strs){
            String sortedS= Stream.of(s.split("")).sorted().collect(Collectors.joining());
            if(!anaMap.containsKey(sortedS)){
                anaMap.put(sortedS, new ArrayList<>(Arrays.asList(s)));
            }else
            {
                anaMap.get(sortedS).add(s);
            }
            

        }
        return new ArrayList<>(anaMap.values());
    }
}