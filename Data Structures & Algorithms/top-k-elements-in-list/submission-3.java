class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
          map.put(nums[i] , map.getOrDefault(nums[i],0) + 1);
        }

        List<Integer>[] bucket = new ArrayList[nums.length+1];

        for(Map.Entry<Integer,Integer> x : map.entrySet()){
            int num = x.getKey();
            int freq = x.getValue();

            if(bucket[freq] == null){
                bucket[freq] = new ArrayList<Integer>();
            }

            bucket[freq].add(num);
        }

        int[] ans = new int[k];
        int count = 0;
        for(int i = bucket.length - 1; i > 0; i--){
            if(bucket[i] == null){
                continue;
            }
            for(int x : bucket[i]){
                if(count == k){
                    break;
                }
                ans[count] = x;
                count++;
            }
        }
        return ans;
    }
}