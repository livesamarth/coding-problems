class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
//         Map<String, List<String>> map = new HashMap<>();
//         List<List<String>> result = new ArrayList<>();
        
//         for(String word : strs) {
//             char[] letters = word.toCharArray();
//             Arrays.sort(letters);
//             String key = new String(letters);
            
//             if(map.containsKey(key)) {
//                 map.get(key).add(word);
//             } else {
//                 List<String> list = new ArrayList<>();
//                 list.add(word);
//                 map.put(key, list);
//             }
//         }
        
//         for(String key : map.keySet()) {
//             List<String> list = map.get(key);
//             if(list.size() > 0) {
//                 result.add(list);        
//             }
//         }
        
//         return result;
        
        Map<String, List<String>> res = new HashMap<>();
        for(String s: strs){
            char[] counts = new char[26]; // max anagram length is 100 chars.
            for(char c: s.toCharArray())
                counts[c-'a']++;
            String schars = new String(counts);
            
            List<String> list = res.getOrDefault(schars, new ArrayList<String>());
            list.add(s);
            res.put(schars, list);
        }
        return new ArrayList<>(res.values());
    }
}