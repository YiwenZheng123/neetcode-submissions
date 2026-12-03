class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> deque = new ArrayDeque<>();
        int n = nums.length;
        int[] result = new int [n-k+1];
        for (int i=0; i<n; i++){
            int left = i-k+1;
            if(!deque.isEmpty() && left > deque.peekFirst()){
                deque.removeFirst();
            }
            while(!deque.isEmpty() && nums[i] > nums[deque.peekLast()]){
                deque.removeLast();
            }
            deque.addLast(i);
            if (i >= k - 1){
                result[left] = nums[deque.peekFirst()];
            }
        }
        return result;
        
        
    }
}
