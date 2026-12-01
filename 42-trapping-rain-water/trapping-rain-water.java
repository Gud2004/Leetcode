class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int[]max_l=new int[n];
        int[] max_r=new int[n];
        if(n==0){
            return 0;
        }

        max_l[0]=height[0];
        for(int i=1;i<n;i++){
            max_l[i]=Math.max(max_l[i-1],height[i]);
        }

        max_r[n-1]=height[n-1];
        for(int i=n-2;i>=0;i--){
            max_r[i]=Math.max(max_r[i+1],height[i]);
        }

            int[]water=new int[n];
            for(int i=0;i<n;i++){
                water[i]=Math.min(max_l[i],max_r[i])-height[i];
            }
            int sum=0;
            for(int i=0;i<n;i++){
                sum+=water[i];
            }

return sum;
    }
}










//         int n=height.length;
//         int[]max_l=new int[n];
//         int[]max_r=new int[n];
//  if(n==0){
//     return 0;
//  }
//         int[]water=new int[n];
//         max_l[0]=height[0];
//         for(int i=1;i<n;i++){
//             max_l[i]=Math.max(max_l[i-1],height[i]);
//         }

//         max_r[n-1]=height[n-1];
//         for(int i=n-2;i>=0;i--){
//             max_r[i]=Math.max(height[i],max_r[i+1]);
//         }



//         for(int i=0;i<n;i++){
//             water[i]=Math.min(max_l[i],max_r[i])-height[i];
//         }


//         int sum=0;
//         for(int i=0;i<n;i++){
//             sum+=water[i];
//         }
//         return sum;
//     }
// }


       