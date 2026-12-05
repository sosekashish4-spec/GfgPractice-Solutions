class Solution {
    int lowerBound(int[] arr, int target) {
         int lo=0;
         int hi=arr.length-1;
         while(lo<=hi){
             int mid=(hi-lo)/2+lo;
             if(arr[mid]<target) lo=mid+1;
            //  else if(arr[mid]==target){
                 
            //  }
             else hi=mid-1;
         }
         return lo;
    }
}
