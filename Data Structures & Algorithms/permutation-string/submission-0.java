class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int left = 0;
        Map<Character, Integer> s1Map = new HashMap<>();
        Map<Character, Integer> windowMap = new HashMap<>();
        for (int i = 0; i < s1.length(); i++){
            char c1 = s1.charAt(i);
            s1Map.put(c1, s1Map.getOrDefault(c1, 0) + 1);
        }
        for (int right=0; right < s2.length(); right++){
            char c2 = s2.charAt(right);
            windowMap.put(c2, windowMap.getOrDefault(c2, 0) + 1);
            if ( right - left + 1 > s1.length()){
                char leftChar = s2.charAt(left);
                windowMap.put(leftChar, windowMap.get(leftChar) - 1);
                if(windowMap.get(leftChar) == 0){
                    windowMap.remove(leftChar);    
                }
                left++;
            }
            if (s1Map.equals(windowMap)) {
                return true;
            }
        }
        return false;

        
    }
}
