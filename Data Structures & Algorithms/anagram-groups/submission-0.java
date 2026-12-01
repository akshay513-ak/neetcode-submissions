class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String, ArrayList<String>> map = new HashMap<>();
        List<List<String>> result = new ArrayList<>();
        for(int i=0; i<strs.length; i++)
        {
            char ch[] = strs[i].toCharArray();
            Arrays.sort(ch);
            String s1 = String.copyValueOf(ch);

            if(!map.containsKey(s1))
                map.put(s1, new ArrayList<String>());
            
            map.get(s1).add(strs[i]);
        }
        for(ArrayList<String> arr: map.values())
        {
            result.add(arr);
        }
        return result;
    }
}
