import java.util.*;

public class arraysLinear {
    //Q1.Majority Element-I(brute)
    public static int majorityElement(int arr[], int num){
        for(int i =0; i<num; i++){
            int cnt =0;
            for(int j =0; j<num; j++){
                if(arr[i]==arr[j]){
                    cnt++;
                }
            }
            if(cnt>num/2){
                return arr[i];
            }
        }
        return -1;
    } 

    //Q1.Majority Element-I(better)
    public static int majorityElement1(int arr[], int num){
        HashMap<Integer, Integer> mpp = new HashMap<>();

        for(int i =0; i<num; i++){
            mpp.put(arr[i], mpp.getOrDefault(arr[i],0)+1);
        }

        for (Map.Entry<Integer, Integer> it : mpp.entrySet()) {
            if (it.getValue() > (num / 2)) {
                return it.getKey();
            }
        }
        return -1;  
    }

    //Q2.Kadane's Algorithm(brute)
    public static int maxSubArray(int arr[], int num){
        int maxi = Integer.MIN_VALUE;
        for(int i =0; i<num; i++){
            for(int j=i;j<num; j++){
                int sum =0;
                for(int k=i; k<=j; k++){
                    sum += arr[k];
                    maxi = Math.max(sum, maxi);
                }
            }
        }
        return maxi;
    }

    //Q2.Kadane's Algorithm(better)
    public static int maxSubArray1(int arr[], int num){
        int maxi = Integer.MIN_VALUE;
        for(int i =0; i<num; i++){
            int sum =0;
            for(int j=i;j<num; j++){
                sum += arr[j];
                maxi = Math.max(sum, maxi);    
            }
        }
        return maxi;
    }

    public static int maxSubArray2(int arr[], int num){
        int maxi= Integer.MIN_VALUE;
        int sum=0;

        for(int i=0; i<num; i++){
            sum += arr[i];

            if (sum>maxi){
                maxi =sum;
            }

            if(sum<0){
                sum=0;
            }
        }
        return maxi;
    }

    // Q3. Majority Element-II (Brute Force)
    public static List<Integer> majorityElementII(int arr[], int n) {
        List<Integer> ls = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (ls.size() == 0 || ls.get(0) != arr[i]) {
                int cnt = 0;
                for (int j = 0; j < n; j++) {
                    if (arr[j] == arr[i]) {
                        cnt++;
                    }
                }
                if (cnt > n / 3) {
                    ls.add(arr[i]);
                }
            }
            if (ls.size() == 2) {
                break;
            }
        }
        return ls;
    }

    public static List<Integer> majorityElementII1(int arr[], int n){
        List<Integer> ls = new ArrayList<>();

        HashMap<Integer, Integer> mpp= new HashMap<>();
        int mm=(n/3) +1 ;
        for(int i =0; i<n;i++){
            mpp.put(arr[i], mpp.getOrDefault(arr[i], 0)+1);
            if(mpp.get(arr[i])==mm){
                ls.add(arr[i]);
            }
            if(ls.size()==2){
                break;
            }
        }
        return ls;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the array: ");
        int n= sc.nextInt();

        int arr[]= new int[n];

        System.out.println("Enter array elements: ");
        for(int i =0; i<n; i++){
            arr[i]= sc.nextInt();
        }

        // //Q1.Call to Majority Element-I(brute)
        // int result = majorityElement(arr, n);
        // System.out.println("Majority Element: " + result);
        // //Q1.Call to Majority Element-I(better)
        // int res= majorityElement1(arr, n);
        // System.out.println("Majority Element: " + res);

        // //Q2.Kadane's Algorithm(brute)
        // System.out.println("Maximum Subarray Sum: " + maxSubArray(arr, n));
        // //Q2.Kadane's Algorithm(better)
        // System.out.println("Maximum Subarray Sum: " + maxSubArray1(arr, n));
        // //Q2.Kadane's Algorithm(optimal)
        // System.out.println("Maximum Subarray Sum: " + maxSubArray2(arr, n));

        //Call to Q3
        List<Integer> result = majorityElementII(arr, n);
        //(brute)
        System.out.println("Majority Elements: " + result);
        //better
        System.out.println("Majority Elements: " + majorityElementII1(arr, n));
        sc.close();
    }
}
