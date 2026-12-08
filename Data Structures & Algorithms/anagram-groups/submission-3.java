class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> hm = new HashMap<>();

        for(String x : strs){

            int[] arr = new int[26];

            for(int i = 0; i < x.length(); i++){
                arr[x.charAt(i) - 'a']++;
            }

            StringBuilder sb = new StringBuilder();
            for(int i = 0; i < arr.length; i++){
                sb.append(arr[i]);
                sb.append("#");
            }

            String key = sb.toString();

            if(!hm.containsKey(key)){
                hm.put(key,new ArrayList<>());
            }
            hm.get(key).add(x);
        }
        return new ArrayList<>(hm.values());
    }
}