class Solution {
    public int getSecondLargest(int[] arr) {
        int fmax=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>fmax){
                fmax=arr[i];
            }
        }
        int smax=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>smax && arr[i]<fmax){
                smax=arr[i];
            }
        }
        return smax;
        
    }
}