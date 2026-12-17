class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> anagrams = new HashMap<>();

        for(String word : strs){
            int[] count  = new int[26];
            for(char c : word.toCharArray()){
                count[c - 'a']++;
            }
            String key = Arrays.toString(count);
            anagrams.computeIfAbsent(key,k -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(anagrams.values());
    }
}
