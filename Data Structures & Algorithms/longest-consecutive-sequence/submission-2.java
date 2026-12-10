class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for(int num: nums){
            numSet.add(num);
        }
        int maxLength = 0;
        for(int num: numSet){
            int curr = num;
            int count = 1;
            if(numSet.contains(num-1)){
                continue;
            }
            while (numSet.contains(curr+1)){
                curr++;
                count++;
            }
            maxLength = Math.max(maxLength, count);
        }
        return maxLength;
    }
}
