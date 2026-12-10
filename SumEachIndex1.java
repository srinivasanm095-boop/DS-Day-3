public class SumEachIndex1 {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int k=2;
        int sum=0;
        for(int i=k;i<arr.length;i++){
            sum+=arr[i];
        }
        System.out.println(sum);

    }
    
}
