class Solution {
    public int longestConsecutive(int[] nums) {
        int n=nums.length;
        Set<Integer> s=new HashSet<>();
        for(int num:nums){
            s.add(num);
        }

      int length=0;
      for(int num:s){
    if(!s.contains(num-1)){
        int x=num;
        int cnt=1;
        while(s.contains(x+1)){
            x=x+1;
            cnt++;
        }
        length=Math.max(length,cnt);
    }
      }
    return length;
      }
    }

































//         int n=nums.length;
//         Set<Integer> s=new HashSet<>();
//         for(int num:nums){
//             s.add(num);
//         }
      
//         int length=0;
//         for(int num:s){
            
//             if(!s.contains(num-1)){
//                 int x=num;
//                 int cnt=1;
//             while(s.contains(x+1)){
//                 x++;
//                 cnt++;
//             }
//             length=Math.max(length,cnt);
//             }

//         }

//         return length;
        
//     }
// }