class Solution {
    public int[] topKFrequent(int[] nums, int k) {
                HashMap<Integer,Integer> countMap = new HashMap<>();
        for(int i: nums){
            countMap.put(i, countMap.getOrDefault(i, 0)+1);
        }       

        ArrayList<Integer>[] freqArr = new ArrayList[nums.length+1];
        for(int i = 0; i < freqArr.length; i++){
            freqArr[i] = new ArrayList<>();
        }

        for(Map.Entry<Integer, Integer> entry: countMap.entrySet()){
            freqArr[entry.getValue()].add(entry.getKey());
        }
        int[] res = new int[k];
        int index = 0;
        for (int i = freqArr.length - 1; i > 0 && index < k; i--) {
            for (int n : freqArr[i]) {
                res[index++] = n;
                if (index == k) {
                    return res;
                }
            }
        }
        return res;
    }
}
