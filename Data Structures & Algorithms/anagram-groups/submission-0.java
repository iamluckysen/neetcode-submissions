class Solution {
    public  List<List<String>> groupAnagrams(String[] str) {
        Map<String, List<String>> map = new HashMap<>();
        for(String s: str){
            char[] chars = new char[26];
            for(char c: s.toCharArray()){
                chars[c - 'a']++;
            }
            map.putIfAbsent(String.valueOf(chars), new ArrayList<>());
            map.get(String.valueOf(chars)).add(s);
        }
        List<List<String>> result = new ArrayList<>(map.values());

        return result;
    }

}
