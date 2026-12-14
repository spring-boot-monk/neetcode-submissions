class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> hMap = new HashMap<>();
        for(String s: strs){
            int[] ch = new int[26];
            for(char c: s.toCharArray()){
                ch[c - 'a']++;
            }
            StringBuilder sb = new StringBuilder();
            for(int i: ch){
                sb.append('#');
                sb.append(i);
            }
            hMap.putIfAbsent(sb.toString(), new ArrayList<String>());
            hMap.get(sb.toString()).add(s);
        }
        return new ArrayList<>(hMap.values());
    }
}
