public class UpdatePrefixSum {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int n=arr.length;
        int index=2;
        int value=10;
        arr[index]=value;
        int prefix[]=new int[n];
        prefix[0]=arr[0];
        for(int i=0;i<n;i++){
            prefix[i]=prefix[i-1]+arr[i];
        }
        for(int i=0;i<n;i++){
            System.out.println(prefix[i]+" ");
        }
        int l=2;
        int r=3;
        int sum=prefix[r]-prefix[l-1];
        System.out.println();
        System.out.println("range sum:"+sum);
    }
    
}
