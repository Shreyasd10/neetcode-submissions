class Solution {
    public boolean isAnagram(String s, String t) {
      Map<Character,Integer> count = new HashMap<>(); 
        char[] sChars = s.toCharArray();
        char[] tChars = t.toCharArray();

        for(char c : sChars){
            int co = count.getOrDefault(c,0);
            co++;
            count.put(c,co);
        }

        for(char c : tChars){
            if(!count.containsKey(c)){
                return false;
            }
            int co = count.get(c);
            co--;
            count.put(c,co);
        }


    return count.values().stream().allMatch(val -> val.equals(0));    }
}
