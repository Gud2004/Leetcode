class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n=piles.length;
        int low=1;
        int high=piles[0];
        for(int i=1;i<n;i++){
            if(piles[i]>high){
                high=piles[i];
            }
        }
        while(low<=high){
            int mid=(low+high)/2;
            int hours=find(mid,piles);
            if(hours<=h){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return low;
    }

    public static int find(int k,int[]piles){
        int total=0;
        for(int i=0;i<piles.length;i++){
            total+=Math.ceil((double)piles[i]/k);
        }  
        return total;
        
          }
}






















    //     int n=piles.length;
    //     int low=1;
    //     int high=piles[0];
    //     for(int i=1;i<n;i++){
    //         if(piles[i]>high){
    //          high=piles[i];
    //         }
    //     }
    //     while(low<=high){
    //         int mid=(low+high)/2;
    //         int hours=check(mid,piles);
    //         if(hours>h){
    //             low=mid+1;
    //         }
    //         else{
    //             high=mid-1;
    //         }
    //     }
    //     return low;
    //     }

    //     public static int check(int mid,int[]piles){
    //         int n=piles.length;
    //         int hours=0;
    //         for(int i=0;i<n;i++){
    //             hours+=Math.ceil((double)piles[i]/mid);
    //         }
    //         return hours;
    //     }
        
    // }