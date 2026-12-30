class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        ArrayList<Integer>[] bucket = new ArrayList[nums.length + 1];

        for(Map.Entry<Integer,Integer> x : map.entrySet()){
            if(bucket[x.getValue()] == null){
            bucket[x.getValue()] = new ArrayList<>();
            }
            bucket[x.getValue()].add(x.getKey());
        }

        int[] ans = new int[k];
        int count = 0;

        for(int i = bucket.length - 1; i >= 0; i--){
            
            if(count == k) return ans;
            if(bucket[i] == null) continue;

            for(int x : bucket[i]){
            if(count == k) return ans;
            ans[count] = x;
            count++; 
            }
        }
        return new int[]{-1, -1};
    }
}