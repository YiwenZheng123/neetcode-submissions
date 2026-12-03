class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        int[] result = new int[k];

        for (int num: nums){
            freq.put(num, freq.getOrDefault(num,0)+1);
        }
        List<List<Integer>> buckets = new ArrayList<>();
        for (int i=0; i<nums.length+1; i++){
            buckets.add(new ArrayList<>());
        }
        for (Map.Entry<Integer, Integer> entry: freq.entrySet()){
            int num = entry.getKey();
            int frequency = entry.getValue();
            buckets.get(frequency).add(num);
        }
        int written = 0;
        for (int i=nums.length; i>0; i--){
            for (int num: buckets.get(i)){
                result[written] = num;
                written++;
                if(written == k){
                    return result;
                }
            }
        }
        return result;
        
        
    }
}
