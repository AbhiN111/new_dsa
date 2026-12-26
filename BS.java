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

    //Q1.Call to Q1.Find peak element(optimal)
    public static int peakElement1(int arr[],int n){
        if(n==1) return 0;
        if(arr[0]>arr[1]) return 0;
        if(arr[n-1]>arr[n-2]) return n-1;
        int low=1, high=n-2;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]>arr[mid+1] &&arr[mid]>arr[mid-1]){
                return mid;
            }else if(arr[mid]>arr[mid-1]){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return -1;
    }

    //Q2.Find minimum in Rotated Sorted Array
    public static int findMin(int arr[], int n){
        int low=0;
        int high =n-1;
        int ans= Integer.MAX_VALUE;
        while(low<=high){
            int mid =(low+high)/2;
            if(arr[low]<=arr[high]){
                ans=Math.min(ans,arr[low]);
                break;
            }
            if(arr[low]<=arr[mid]){
                ans=Math.min(ans,arr[low]);
                low=mid+1;
            }else{
                ans=Math.min(ans,arr[mid]);
                high=mid-1;
            }
        }
        return ans;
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

        // //Call to Q1.Find peak element(brute)
        // System.out.println("Peak element is: " + peakElement(arr, n));
        // //Call to Q1.Find peak element(optimal)
        // System.out.println("Peak element is: " + peakElement(arr, n));

        //Q2.Find minimum in Rotated Sorted Array
        System.out.println("Minimum element in the rotated array is: " + findMin(arr, n));

    }
}
