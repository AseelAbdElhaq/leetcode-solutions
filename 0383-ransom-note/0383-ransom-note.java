class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        Map<Character, Integer> map1 = new HashMap<>();   // letters I need
        Map<Character, Integer> map2 = new HashMap<>();   // letters I have

        for (int i = 0; i < ransomNote.length(); ++i) {
            char x = ransomNote.charAt(i);
            if (!map1.containsKey(x)) {
                map1.put(x, 1);
            } else {
                map1.put(x, map1.get(x) + 1);
            }
        }

        for (int i = 0; i < magazine.length(); ++i) {
            char x = magazine.charAt(i);
            if (!map2.containsKey(x)) {
                map2.put(x, 1);
            } else {
                map2.put(x, map2.get(x) + 1);
            }
        }

        for (int j = 0; j < ransomNote.length(); ++j) {
            char z = ransomNote.charAt(j);
            if (!map2.containsKey(z)) {
                return false;                   
            }
            if (map2.get(z) < map1.get(z)) {
                return false;                   
            }
        }
        return true;                            
    }
}