public class RangeSumQuery {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int n=arr.length;
        int prefix[]=new int[n];
        prefix[0]=arr[0];
        for(int i=0;i<n;i++){
            prefix[i]=prefix[i-1]+arr[i];
        }
        int l[]={1,2};
        int r[]={3,4};
        for(int i=0;i<l.length;i++){
            int sum=prefix[r[i]];
            if(l[i]>0){
                sum=sum-prefix[l[i]-1];
            }
            System.out.println(sum);
        }
    }
    
}
