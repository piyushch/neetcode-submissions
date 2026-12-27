class Solution {
    public int longestConsecutive(int[] nums) {


        Set<Integer> seen=new HashSet<>();
        Arrays.stream(nums).forEach(seen::add);
        int longest=0;
        for (int n : seen){
        
        if(!seen.contains(n-1)){
            int length=1;
            while (seen.contains(n+1)){
                length++;
                n=n+1;
            }
            longest=Integer.max(length,longest);
        }

        }


        return longest;

    }
}