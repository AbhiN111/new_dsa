import java.util.*;

public class arraysDnC {
    //Q1.Count Inversions(Brute)
    public static long numberOfInversions(int arr[], int n){
        long cnt=0;
        for(int i=0;i<n;i++){
            for(int j= i+1;j<n;j++){
                if(arr[i]>arr[j]){
                    cnt+=1;
                }
            }
        }
        return cnt;
    }

    //Q2.Reverse pairs(brute)
    public static long reversePairs(int arr[], int n){
        long cnt=0;
        for(int i=0;i<n;i++){
            for(int j= i+1;j<n;j++){
                if(arr[i]>2*arr[j]){
                    cnt+=1;
                }
            }
        }
        return cnt;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();

        System.out.print("Enter elements of the array: ");
        int arr[]=new int[n];
        for(int i =0; i<n; i++){
            arr[i]=sc.nextInt();
        }

        //Call to Q1.Count Inversions(Brute)
        System.out.println("Number of inversions: " + numberOfInversions(arr, n));

        //Call to Q2.Revrse Pairs(Brute)
        System.out.print("Number of inversions: " + reversePairs(arr, n));
    }
}
