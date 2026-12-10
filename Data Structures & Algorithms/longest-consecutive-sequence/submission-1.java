class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num: nums){
            set.add(num);
        }
        int maxLength = 0;
        for(int num: set){
            int curr = num;
            int count = 1;
            if(set.contains(num-1)){
                continue;
            }
            while (set.contains(curr+1)){
                curr++;
                count++;
                
            }
            maxLength = Math.max(maxLength, count);
        }
        return maxLength;
    }
}
