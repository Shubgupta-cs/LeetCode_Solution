class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        int count = 0;
        Map<String,Integer> map = new HashMap<>();
        for(String w : s1.split(" ")){
            map.put(w,map.getOrDefault(w,0) +1);
        }
        for(String w : s2.split(" ")){
            map.put(w,map.getOrDefault(w,0)+1);
        }
        List<String> result = new ArrayList<>();
        for(Map.Entry<String,Integer> entry : map.entrySet()){
            if(entry.getValue() == 1){
                result.add(entry.getKey());
            }
        }
        return result.toArray(new String[0]);
    }
}