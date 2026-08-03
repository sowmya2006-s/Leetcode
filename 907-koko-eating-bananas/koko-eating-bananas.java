class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int s=1,e=0,ans=e;
        for(int i:piles){
            s=Math.min(s,i);
            e=Math.max(e,i);
        }
        while(s<=e){
            int mid=s+(e-s)/2;

            if(isposiable(piles,h,mid)){
                ans=mid;
                e=mid-1;

            }
            else{
                s=mid+1;
            }

        }
        return ans;

    }
    public boolean isposiable(int[] arr, int h,int mid){
        long hr=0;
        
        for(int i:arr){
            hr+=(i+mid-1)/mid;
           

        }
        
        return hr<=h;


    }
}