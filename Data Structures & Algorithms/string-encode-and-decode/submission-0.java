class Solution {

    public String encode(List<String> strs) {
        if(strs.isEmpty()){
            return "";
        }
        StringBuilder result = new StringBuilder();
        List<Integer> sizes = new ArrayList<>();
        for(String str: strs){
            result.append(str.length()).append('#').append(str);
        }

        return result.toString();

    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        for(int i=0; i<str.length();){
            int sep = str.indexOf('#', i);
            int len = Integer.parseInt(str.substring(i, sep));
            int start = sep+1;
            int end = start + len;
            result.add(str.substring(start, end));
            i=end;
        }
        return result;

    }
}
