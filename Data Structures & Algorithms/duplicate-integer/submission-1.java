class Solution {
    public boolean hasDuplicate(int[] nums) {
       //edge cases
       if (nums.length<=1) return false;
      Set<Integer> set =new  HashSet<>();
       for ( int n : nums) {
         if(set.add(n)==false) return true;
       }
       return false;
    }
}