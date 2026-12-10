public class Equilibrim1{
    public static void main(String[] args) {
        int arr[] = {1, 3, 5, 2, 2};
        int len = arr.length;
        int suffix[] = new int[len];

        suffix[len - 1] = arr[len - 1];

        for (int i = len - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + arr[i];
        }

        int prefix = 0;

        for (int k = 0; k < len; k++) {
            int rightSum = suffix[k] - arr[k];

            if (prefix == rightSum) {
                System.out.println("index:" + k);
            }

            prefix = prefix + arr[k];
        }
    }
}