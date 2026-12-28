class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int arr[]=new int[n+1];
        for(int i=0;i<n;i++){
            if(lights[i]>0){
                int left=Math.max(0,i-lights[i]);
                int right=Math.min(n-1,i+lights[i]);
                arr[left]++;
                arr[right+1]--;
            }
        }
        int visit[]=new int[n];
        int curr=0;
        for(int i=0;i<n;i++){
            curr+=arr[i];
            visit[i]=curr;
        }
        int res=0;
        int i=0;
        while(i<n){
            if(visit[i]>0){
                i++;
            }
            else{
                res++;
                i+=3;
            }
        }
        return res;
    }
}