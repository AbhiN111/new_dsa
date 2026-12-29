import java.util.*;

public class BSonAns {
    //Q1.Find Nth root of a number
    public static double multiply(int mid, int n){
        double ans =1;
        for(int i=0;i<n;i++){
            ans *= mid;
        }
        return ans;
    }
    //continue
    public static int nthRoot(int n, int m){
        int low=1;
        int high=m;
        while(low<=high){
            int mid=(low+high)/2;
            double ans = multiply(mid, n);
            if(ans==m){
                return mid;
            }else if(ans>m){
                high=mid;
            }else{
                low=mid;
            }
        }
        return -1;
    }

    //Q2.Koko eating bananas(better)
    public static long count(int arr[], int speed, int n) {
        long totalHrs = 0;

        for (int i = 0; i < n; i++) {
            totalHrs += (arr[i] - 1) / speed + 1;
        }

        return totalHrs;
    }
    //continue
    public static long max(int arr[], int n) {
        long maxi = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] > maxi) {
                maxi = arr[i];
            }
        }

        return maxi;
    }
    //continue
    public static long kokoBanana(int arr[], int n, int h) {
        long maxi = max(arr, n);
        for (int speed = 1; speed <= maxi; speed++) {
            if (count(arr, speed, n) <= h) {
                return speed;
            }
        }
        return -1;
    }

    //Q2.Koko eating bananas(optimal)
    public static long kokoBanana1(int arr[], int n, int h) {
        long low = 1;
        long high = max(arr, n);
        long ans = 0;

        while (low <= high) {
            long mid = (low + high) / 2;

            long totalHrs = count(arr, (int) mid, n);

            if (totalHrs <= h) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }
    
    public static void main(String[] args) {
        Scanner  sc= new Scanner(System.in);

        // //Call to Q1.Find Nth root of a number
        // System.out.print("Enter the value of n: ");
        // int n=sc.nextInt();
        // System.out.print("Enter the value of m: ");
        // int m = sc.nextInt();
        // System.out.println("Nth root is: "+ nthRoot(n, m));

        //Call to Q2. Koko eating bananas
        System.out.print("Enter the size of the array: ");
        int n= sc.nextInt();

        System.out.println("Enter the elements of the array: ");
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        System.out.println("Enter the value of h: ");
        int h = sc.nextInt();
        //Call to Q2.Koko eating bananas(better)
        System.out.println("Minimum eating speed: " + kokoBanana(arr, n, h));
        //Call to Q2.Koko eating bananas(optimal)
        System.out.println("Minimum eating speed: " + kokoBanana1(arr, n, h));
    }
    
}
