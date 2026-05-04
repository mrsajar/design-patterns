package OrderManagement.manage;

public class PrefixSuffix {
    public static void main(String[] args) {
        /*
        Suffix: 120 60 20 5 1
        Prefix: 1 1 2 6 24

         */
        int[] arr = {1,2,3,4,5};
        int n = arr.length;

        int[] prefix = new int[n];
        int[] suffix = new int[n];

        // Prefix product
        int left = 1;
        for(int i = 0; i < n; i++){
            prefix[i] = left;
            left *= arr[i];
        }

        // Suffix product
        int right = 1;
        for(int i = n - 1; i >= 0; i--){
            suffix[i] = right;
            right *= arr[i];
        }

        // Print suffix
        System.out.print("Suffix: ");
        for(int val : suffix){
            System.out.print(val + " ");
        }

        System.out.println();

        // Print prefix
        System.out.print("Prefix: ");
        for(int val : prefix){
            System.out.print(val + " ");
        }
    }
}