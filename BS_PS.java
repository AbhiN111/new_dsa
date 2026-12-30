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

        System.out.print("Enter the value of k: ");
        int k= sc.nextInt();

        System.out.println("Element at Kth position is: " + kthElement(arr1, arr2, n, m, k));

    }
}