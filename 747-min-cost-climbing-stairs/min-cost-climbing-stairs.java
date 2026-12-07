class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n=cost.length;
        int[]dp=new int[n+1];
        dp[0]=cost[0];
        dp[1]=cost[1];

        for(int i=2;i<n;i++){
            dp[i]=cost[i]+Math.min(dp[i-1],dp[i-2]);
        }
        return Math.min(dp[n-1],dp[n-2]);
    }
}



































//         int n=cost.length;
//         return Math.min(solving(n-1,cost),solving(n-2,cost));
//     }

//     public static int solving(int i,int[]cost){
//         if(i==0)return cost[0];
//         if(i==1)return cost[1];
//         return Math.min(solving(i-1,cost),solving(i-2,cost))+cost[i];
//  }


//     }
        // int n=cost.length;
        // int[]dp=new int[n+1];
        // dp[0]=cost[0];
        // dp[1]=cost[1]; 
        // for(int i=2;i<n;i++){
        //     dp[i]=cost[i]+Math.min(dp[i-1],dp[i-2]);
       // }
        // return Math.min(dp[n-1],dp[n-2]);
        //     }
// }

        
//     }
// }