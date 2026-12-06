class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String , List<String>> group = new HashMap<>();
        for(String word : strs) // for (dataType variable : array) 
        {
            char[] characters = word.toCharArray();
            Arrays.sort(characters);
            String key = new String(characters); //String variableName = new String(characterArray);

            if (group.containsKey(key)) {
                group.get(key).add(word);
            } 
            else {
                List<String> list = new ArrayList<>();
                list.add(word);
                group.put(key, list);
            }
        }
        return new ArrayList<>(group.values());
    }
}

