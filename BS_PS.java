import java.util.*;

public class BS_PS {
    //Q1.Kth Element of Two Sorted Arrays
    public static int kthElement(int arr1[], int arr2[], int n, int m, int k) {

        if (n > m) {
            return kthElement(arr2, arr1, m, n, k);
        }

        int low = Math.max(0, k - m);
        int high = Math.min(k, n);

        while (low <= high) {

            int cut1 = (low + high) >> 1;
            int cut2 = k - cut1;

            int l1 = cut1 == 0 ? Integer.MIN_VALUE : arr1[cut1 - 1];
            int l2 = cut2 == 0 ? Integer.MIN_VALUE : arr2[cut2 - 1];

            int r1 = cut1 == n ? Integer.MAX_VALUE : arr1[cut1];
            int r2 = cut2 == m ? Integer.MAX_VALUE : arr2[cut2];

            if (l1 <= r2 && l2 <= r1) {
                return Math.max(l1, l2);
            }
            else if (l1 > r2) {
                high = cut1 - 1;
            }
            else {
                low = cut1 + 1;
            }
        }
        return -1;
    } 

    //Q2.Median of 2 sorted arrays
    public static double findMedianSortedArrays(int arr1[], int arr2[], int n, int m) {
        if (m<n){
            return findMedianSortedArrays(arr2, arr1, n, m);
        }

        int n1 = arr1.length;
        int n2 = arr2.length;

        int low = 0;
        int high = n1;

        while (low <= high) {

            int cut1 = (low + high) / 2;
            int cut2 = (n1 + n2 + 1) / 2 - cut1;

            int left1 = (cut1 == 0) ? Integer.MIN_VALUE : arr1[cut1 - 1];
            int left2 = (cut2 == 0) ? Integer.MIN_VALUE : arr2[cut2 - 1];

            int right1 = (cut1 == n1) ? Integer.MAX_VALUE : arr1[cut1];
            int right2 = (cut2 == n2) ? Integer.MAX_VALUE : arr2[cut2];

            if (left1 <= right2 && left2 <= right1) {

                // Odd total length
                if ((n1 + n2) % 2 != 0) {
                    return Math.max(left1, left2);
                }

                // Even total length
                return (Math.max(left1, left2)
                        + Math.min(right1, right2)) / 2.0;
            }

            else if (left1 > right2) {
                high = cut1 - 1;
            }

            else {
                low = cut1 + 1;
            }
        }

        return 0.0;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array 1: ");
        int n = sc.nextInt();

        System.out.print("Enter the elements of array 1: ");
        int arr1[]= new int[n];
        for(int i =0;i<n;i++){
            arr1[i]=sc.nextInt();
        }

        System.out.print("Enter the size of array 2: ");
        int m=sc.nextInt();

        System.out.print("Enter the elements of array 2: ");
        int arr2[]=new int[m];
        for(int i=0;i<m;i++){
            arr2[i]=sc.nextInt();
        }


        // //Call to Q1.Kth element of 2 sorted arrays
        // System.out.print("Enter the value of k: ");
        // int k= sc.nextInt();
        // System.out.println("Element at Kth position is: " + kthElement(arr1, arr2, n, m, k));

        //Call to Q2.Median of 2 sorted arrays
        System.out.println("Median element is: " + findMedianSortedArrays(arr1, arr2, n ,m));
    }
}