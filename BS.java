import java.util.*;

public class BS {

    //Q1.Find peak element
    public static int peakElement(int arr[], int n){
        for(int i =0;i<n;i++){
            if((i==0 || arr[i-1]<arr[i]) && (i==n-1 || arr[i]>arr[i+1])){
                return arr[i];
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int n= sc.nextInt();

        System.out.println("Enter the elements of the array: ");
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        //Call to Q1.Find peak element(brute)
        System.out.println("Peak element is: " + peakElement(arr, n));
    }
}
