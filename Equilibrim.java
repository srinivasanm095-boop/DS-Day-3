public class Equilibrim{
    public static void main(String[] args){
        int arr[]={1,3,5,2,2};
        int len=arr.length;
        int pivot=-1;
        for(int k=1;k<len-2;k++){
            int leftSum=0;
            int rightSum=0;
            pivot=k;
            for(int i=0;i<len;i++){
                if(i<pivot){
                    leftSum=leftSum+arr[i];
                }
                else if(i>pivot){
                    rightSum=rightSum+arr[i];
                }
                if(leftSum==rightSum){
                    System.out.println("index:"+pivot);
                    break;
                }
            }

        }
    }
}