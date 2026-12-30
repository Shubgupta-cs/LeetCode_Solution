class Solution {
    public int countWords(String[] arr1, String[] arr2) {
        int count = 0;
        Map<String,Integer> hs = new HashMap<>();
        Map<String,Integer> hs1 = new HashMap<>();
        for(int i = 0;i<arr1.length;i++){
            hs.put(arr1[i],hs.getOrDefault(arr1[i],0)+1);
        }
        for(int i = 0;i<arr2.length;i++){
            hs1.put(arr2[i],hs1.getOrDefault(arr2[i],0)+1);
        }
        for(String w : arr1){
            if(hs.get(w) == 1 && hs1.getOrDefault(w,0) == 1) count++;
        }
        return count;

    }
}