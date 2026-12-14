class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> hMap = new HashMap<>();
        for(String s: strs){
            int[] ch = new int[26];
            for(char c: s.toCharArray()){
                ch[c - 'a']++;
            }
            String key = Arrays.toString(ch);
            hMap.putIfAbsent(key, new ArrayList<String>());
            hMap.get(key).add(s);
        }
        return new ArrayList<>(hMap.values());
    }
}
