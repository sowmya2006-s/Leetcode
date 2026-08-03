class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int s=0,e=0,ans=-1;
        for(int i:bloomDay){
            e =Math.max(e,i);
            s=Math.min(s,i);
        }
        while(s<=e){
            int mid = s+(e-s)/2;
            if(isposibal(bloomDay,m,k,mid)){
                ans = mid;
                e = mid-1;
            }
            else{
                s = mid+1;
            }
        }
        return ans;
        
        
    }
    public boolean isposibal(int[] arr, int m, int k,int mid){
        int fl=0;
        int bo =0;

        for(int i:arr){
            
            if(i<=mid){
                fl++;
                if(fl==k){
                    bo++;
                    fl=0;
                }
            }
            else{
                fl=0;
            }
        }
        if(bo>=m){
            return true;
        }
        return false;
    }
}