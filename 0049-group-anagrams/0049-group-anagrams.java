class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>>  ans=new HashMap<>();
        for(String word:strs){
            String key = generateKey(word);
            if(!ans.containsKey(key)) {
                ans.put(key,new ArrayList<>());
                
            }
            ans.get(key).add(word);
        }
        return new ArrayList<>(ans.values());
    }
    public String generateKey(String word){
        int[] arr = new int [26];
        for(char c:word.toCharArray()) arr[c-'a']++;
        return String.valueOf(Arrays.toString(arr));
    }
}