
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        if (k==0){
            return new int[0];
        }
        Map<Integer, Integer> freq = new HashMap<>();
        for(int n : nums){
            freq.merge(n,1,Integer::sum);
        }

        List<Integer>[] buckets=new List[nums.length+1];
        freq.forEach((key, value) -> {
            if (buckets[value] == null) {
                buckets[value] = new ArrayList<Integer>();
               }
                buckets[value].add(key);
        });
               int[] result = new int[k];
        int count = 0;
        for (int i = buckets.length - 1; i >= 0 && count < k; i--) {
            if (buckets[i] != null) {
                for (int number : buckets[i]) {
                    result[count++] = number;
                    if (count == k) {
                        return result;
                    }
                }
            }
        }
        return new int[0];
    }
}