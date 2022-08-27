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
        
        Map<String, List<String>> result = new HashMap<>();
        
        for(String word: strs){
            char[] counts = new char[26]; 
            
            for(char c: word.toCharArray())
                counts[c-'a']++;
            
            String key = new String(counts);
            List<String> list = result.getOrDefault(key, new ArrayList<String>());
            list.add(word);
            result.put(key, list);
        }
        return new ArrayList<>(result.values());
    }
}