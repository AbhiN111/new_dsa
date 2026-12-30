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

    //Q3.Aggressive Cows(brute)
    public static boolean canWePlace(int arr[], int dist, int cows) {
        int cntCows = 1;
        int last = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] - last >= dist) {
                cntCows++;
                last = arr[i];
            }

            if (cntCows >= cows) {
                return true;
            }
        }

        return false;
    }
    // Continue
    public static int aggressiveCows(int arr[], int n, int cows) {

        Arrays.sort(arr);

        int limit = arr[n - 1] - arr[0];

        for (int i = 1; i <= limit; i++) {
            if (canWePlace(arr, i, cows)) {
                continue;
            } else {
                return i - 1;
            }
        }

        return limit;
    }

    //Q5.Aggressive Cows(optimal)
    public static int aggressiveCows1(int arr[], int n, int cows) {

        Arrays.sort(arr);

        int low = 1;
        int high = arr[n - 1] - arr[0];

        while (low <= high) {
            int mid = (low+high) / 2;

            if (canWePlace(arr, mid, cows)) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return high;
    }

    //Q4.Book Allocation Problem
    public static int arraySum(int arr[], int n){
        int total=0;
        for(int i =0;i<n;i++){
            total+=arr[i];
        }
        return total;
    }
    //continue
    public static boolean allocationIsPossible(int arr[], int n, int k, int pages){
        int students=1;
        int pagesStudent=0;

        for(int i=0;i<n;i++){
            if (pagesStudent + arr[i] <= pages) {
                pagesStudent += arr[i];
            } else {
                students++;
                pagesStudent = arr[i];
            }

            if (students > k) {
                return false;
            }
        }
        return true;
    }
    //continue
    public static int bookAllocation(int arr[], int n, int k){
        if (k > n) {
            return -1;
        }

        int low=arr[0];
        int high=arraySum(arr, n);
        int res=-1;
        
        while(low<=high){
            int mid=(low+high)/2;
            if(allocationIsPossible(arr, n, k, mid)==true){
                res=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return res;
    }

    //Q5.Matrix Median(brute)
    public static int MM(int mat[][], int r,int c){
        List<Integer> ls= new ArrayList<>();
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                ls.add(mat[i][j]);
            }
        }
        Collections.sort(ls);
        return ls.get((r*c)/2);
    }

    // Q5. Matrix Median (optimal)
    public static int upperBound(int arr[], int x, int m) {
        int low = 0;
        int high = m - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] <= x) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return low;
    }

    // Continue
    public static int countSmallEqual(int mat[][], int n, int m, int x) {
        int cnt = 0;

        for (int i = 0; i < n; i++) {
            cnt += upperBound(mat[i], x, m);
        }

        return cnt;
    }

    // Continue
    public static int matrixMedian(int mat[][], int n, int m) {

        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            low = Math.min(low, mat[i][0]);
            high = Math.max(high, mat[i][m - 1]);
        }

        int req = (n * m) / 2;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            int smallEqual = countSmallEqual(mat, n, m, mid);

            if (smallEqual <= req) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return low;
    }
    
    public static void main(String[] args) {
        Scanner  sc= new Scanner(System.in);

        // //Call to Q1.Find Nth root of a number
        // System.out.print("Enter the value of n: ");
        // int n=sc.nextInt();
        // System.out.print("Enter the value of m: ");
        // int m = sc.nextInt();
        // System.out.println("Nth root is: "+ nthRoot(n, m));

        // System.out.print("Enter the size of the array: ");
        // int n= sc.nextInt();

        // System.out.println("Enter the elements of the array: ");
        // int arr[]=new int[n];
        // for(int i=0;i<n;i++){
        //     arr[i]=sc.nextInt();
        // }

        //Call to Q2. Koko eating bananas
        // System.out.println("Enter the value of h: ");
        // int h = sc.nextInt();
        // //Call to Q2.Koko eating bananas(better)
        // System.out.println("Minimum eating speed: " + kokoBanana(arr, n, h));
        // //Call to Q2.Koko eating bananas(optimal)
        // System.out.println("Minimum eating speed: " + kokoBanana1(arr, n, h));

        // //Q3.Aggresive Cows(brute)
        // System.out.print("Enter the number of cows: ");
        // int cows=sc.nextInt();
        // System.out.print("Brute: " + aggressiveCows(arr.clone(), n, cows));
        // //Aggresive Cows(optimal)
        // System.out.println("Optimal: " + aggressiveCows1(arr.clone(), n, cows));

        // //Q4.Book Allocation Problem
        // System.out.print("Enter the value of k: ");
        // int k = sc.nextInt();
        // System.out.println("Solutoin is: "+bookAllocation(arr, n, k));

        
        System.out.print("Enter the number of rows: ");
        int r= sc.nextInt();
        System.out.print("Enter the number of coloums: ");
        int c=sc.nextInt();
        int mat[][] = new int[r][c];

        System.out.println("Enter matrix elements:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                mat[i][j] = sc.nextInt();
            }
        }
        //Q5.Matrix Median(brute)
        System.out.println("Median of matrix is: "+ MM(mat, r, c));
        //Q5.Matrix Median(optimal)
        System.out.println("Median of matrix is: "+ matrixMedian(mat, r, c));

    }
    
}
