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

    //Q3.Search in rotated sorted array-II
    public static boolean search(int arr[], int n, int target){
        int low=0;
        int high = n-1;
        while(low<=high){
            int mid = (low+high)/2;
            if (arr[mid] == target) {
                return true;
            }
            if(arr[low]==arr[mid] && arr[mid]==arr[high]){
                low++;
                high--;
                continue;
            }
            if(arr[low]<=arr[mid]){
                if(arr[low]<=target && target<arr[mid]){
                    high=mid-1;
                }else{
                    low=mid+1;
                }
            }else {

                if (arr[mid] < target && target <= arr[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        return false;
    }

    //Q4.Single element in sorted array(brute)
    public static int singleElement(int arr[],int n){
        if(n==1) return arr[0];
        for(int i=0;i<n;i++){
            if(i==0){
                if(arr[i]!=arr[i+1]) return arr[i];
            }else if(i==n-1){
                if(arr[n-1]!=arr[n-2]) return arr[n-1];
            }else{
                if(arr[i]!=arr[i+1] && arr[i]!=arr[i-1]) return arr[i];
            }
        }
        return -1;
    }

    //Q4.Single element in sorted array(optimal)
    public static int singleElement1(int arr[], int n){
        if(n==1) return arr[0];
        if(arr[0]!=arr[1]) return arr[0];
        if(arr[n-1]!=arr[n-2]) return arr[n-1];

        int low=1;
        int high=n-2;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]!= arr[mid+1] && arr[mid]!=arr[mid-1]){
               return arr[mid]; 
            } 
            if(mid%2==1 && arr[mid]!=arr[mid-1] || mid%2==0 && arr[mid]!=arr[mid+1]){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return -1;
    }  
    
    //Q5.Search in 2D matrix - II(better)
    public static int[] search(int mat[][], int n, int target){
        for(int i=0;i<n;i++){
            int ind= bs(mat[i], target);

            if(ind!=-1){
                return new int[]{i, ind};
            }
        }
        return new int[]{-1,-1};
    }
    //continue
    public static int bs(int arr[], int target){
        int low=0;
        int high=arr.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            
            if(arr[mid]==target){
                return arr[0];
            }else if(arr[mid]<target){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return -1;
    }

    //Q5.Search in 2D matrix - II(optimal)
    public static int[] search1(int mat[][], int n, int m, int target){
        int row=0;
        int col=m-1;
        while(row<n && col>=0){
            if(mat[row][col]==target){
                return new int[]{row,col};
            }else if(mat[row][col]<target){
                row++;
            }else{
                col--;
            }
        }
        return new int[]{-1,-1};
    }

    //Q6.Find Peak Element - II
    public static int[] findPeak(int mat[][], int n, int m){
        int low=0;
        int high =m-1;
        while(low<=high){
            int mid=(low+high)/2;
            int row=max(mat, n, m, mid);
            int left= mid-1 >= 0 ? mat[row][mid-1] : -1;
            int right= mid+1 < m ? mat[row][mid+1] : -1;
            if(mat[row][mid]>left && mat[row][mid]>right){
                return new int[]{row, mid};
            }else if(mat[row][mid]<left){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return new int[]{-1,-1};
    }
    //continue
    public static int max(int mat[][], int n, int m, int col) {
        int maxValue = -1;
        int index = -1;

        for (int i = 0; i < n; i++) {
            if (mat[i][col] > maxValue) {
                maxValue = mat[i][col];
                index = i;
            }
        }
        return index;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // System.out.print("Enter the size of the array: ");
        // int n= sc.nextInt();

        // System.out.println("Enter the elements of the array: ");
        // int arr[]=new int[n];
        // for(int i=0;i<n;i++){
        //     arr[i]=sc.nextInt();
        // }

        // //Call to Q1.Find peak element(brute)
        // System.out.println("Peak element is: " + peakElement(arr, n));
        // //Call to Q1.Find peak element(optimal)
        // System.out.println("Peak element is: " + peakElement(arr, n));

        // //Q2.Find minimum in Rotated Sorted Array
        // System.out.println("Minimum element in the rotated array is: " + findMin(arr, n));

        // //Call to Q3.Search in rotated sorted array-II
        // System.out.print("Enter target: ");
        // int target = sc.nextInt();
        // System.out.println("Element found: " + search(arr, n, target));

        // //Call to Q4.Single element in sorted array(brute)
        // System.out.println("Single Element: " + singleElement(arr, n));
        // //Call to Q4.Single element in sorted array(optimal)
        // System.out.println("Single Element: " + singleElement1(arr, n));

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int m = sc.nextInt();

        int mat[][] = new int[n][m];

        System.out.println("Enter matrix elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        // System.out.print("Enter target: ");
        // int target = sc.nextInt();
        // //Call to Q5.Search in 2D matrix - II(better)
        // int[] result = search(mat, n, target);
        // System.out.println("Indices: " + Arrays.toString(result));
        // //Call to Q5.Search in 2D matrix - II(optimal)
        // int[] result1 = search1(mat, n, m, target);
        // System.out.println("Indices: " + Arrays.toString(result1));

        //Call to Q6.
        int ans[] = findPeak(mat, n, m);
        System.out.println("Peak Element Index: [" + ans[0] + ", " + ans[1] + "]");
    }
}
