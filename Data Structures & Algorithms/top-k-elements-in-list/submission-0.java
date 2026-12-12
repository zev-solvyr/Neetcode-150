class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        //Counting freq of each element
        Map<Integer,Integer> map= new HashMap<>();

        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }

        //Storing element in buckets based on their freq
        List<Integer>[] buckets= new List[nums.length+1];

        for(int num: map.keySet()){
            int freq= map.get(num);

            if(buckets[freq]==null){
                buckets[freq]=new ArrayList<>();
            }

            buckets[freq].add(num);
        }

        //collecting the top elements in reverse
        int[] result= new int[k];
        int index=0;

        for(int i=buckets.length-1;i>0;i--){
            if(buckets[i]==null){
                continue;
            }

            for(int num:buckets[i]){
                result[index++]=num;

                if(index==k){
                    return result;
                }
            }
        }

        return result;
    }
}