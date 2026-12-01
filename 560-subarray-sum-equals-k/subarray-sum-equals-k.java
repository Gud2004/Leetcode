class Solution {
    public int subarraySum(int[] nums, int k) {
        int n=nums.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        int prefix=0;
        int count=0;
        for(int i=0;i<n;i++){
            prefix+=nums[i];
            if(map.containsKey(prefix-k)){
                count+=map.get(prefix-k);
            }
            map.put(prefix,map.getOrDefault(prefix,0)+1);


            }
            return count;
    }

        }





























       // int n=nums.length;
//         HashMap<Integer,Integer> map=new HashMap<>();
//         int sum=0;
//         map.put(0,1);
//         int count=0;
//         for(int i=0;i<n;i++){
//             sum+=nums[i];
//             int needed=sum-k;
//             if(map.containsKey(needed)){
//                 count+=map.get(needed);
//                 }
//                 map.put(sum,map.getOrDefault(sum,0)+1);

//         }
//         return count;
        
//     }
// }