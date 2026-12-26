import java.util.*;

public class hashing {
    public static int[] twoSum(int arr[], int n, int target){
        //Q1.2 Sum
        HashMap<Integer,Integer> mpp= new HashMap<>();

        for(int i=0;i<n;i++){
            int a=arr[i];
            int more= target-a;
            if(mpp.containsKey(more)){
                return new int[]{mpp.get(more),i};
            }
            mpp.put(a,i);
        }
        return new int[]{-1,-1};
    }

    //Q2.Longest Consecutive Sequence in an Array
    public static int longestConsecutive(int[] arr, int n) {
        if(n==0) return 0;
        HashSet<Integer> st = new HashSet<>();
        int longest=1;
        for(int i=0;i<n ;i++){
            st.add(arr[i]);
        }
        for (int it : st) {
            if (!st.contains(it - 1)) {
                int cnt = 1;
                int x = it;
                while (st.contains(x + 1)) {
                    x = x + 1;
                    cnt++;
                }
                longest = Math.max(longest, cnt);
            }
        }
        return longest;
    }

    //Q3.Longest subarray with sum K(brute)
    public static int longestSubarray(int arr[], int n, int target){
        int len =0;

        for(int i=0;i<n;i++){
            long sum=0;
            for(int j=i;j<n;j++){
                sum += arr[j];
                if(sum==target){
                    len=Math.max(len, j-i+1);
                }  
            } 
        }
        return len;
    }

    //Q3.Longest subarray with sum K(better)
    public static int longestSubarray1(int arr[], int n, int target){
        Map<Long, Integer> preSumMap= new HashMap<>();
        int maxLen=0;
        long sum=0;

        for(int i=0; i<n; i++){
            sum+=arr[i];
            if(sum==target){
                maxLen=Math.max(maxLen, i+1);

            }

            long rem = sum-target;
            if(preSumMap.containsKey(rem)){
                int len = i-preSumMap.get(rem);
                maxLen=Math.max(maxLen, len);
            }

            if(!preSumMap.containsKey(sum)){
                preSumMap.put(sum, i);
            }
        }
        return maxLen;
    }

    //Q3.Longest subarray with sum K(optimal)
    public static int longestSubarray2(int arr[], int n, int target){
        int maxLen=0;
        int left=0;
        int right=0;
        int sum=arr[0];

        while(right<n){
            while(left<=right && sum>target){
                sum-=arr[left];
                left++;
            }
            if(sum==target){
                maxLen=Math.max(maxLen, right-left+1);
            }
            right++;
            if(right<n) sum+=arr[right];
        }
        return maxLen;
    }

    //Q4.Count subarrays with given sum(brute)
    public static int subarraySum(int arr[], int n, int target){
        int cnt=0;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                int sum =0;
                for(int k=i;k<=j;k++){
                    sum+=arr[k];
                }
                if(sum==target){
                    cnt++;
                }
            }
        }
        return cnt;
    }

    //Q4.Count subarrays with given sum(better)
    public static int subarraySum2(int arr[], int n, int target){
        int cnt=0;
        for(int i=0;i<n;i++){
            int sum =0;
            for(int j=i;j<n;j++){
                sum+=arr[j];
                if(sum==target){
                    cnt++;
                }
            }
        }
        return cnt;
    }

    //Q4.Count subarrays with given sum(optimal)
    public static int subarraySum3(int arr[], int n, int target){
        HashMap<Integer, Integer> mpp = new HashMap<>();
        mpp.put(0, 1);
        int preSum=0;
        int cnt=0;
        for(int i=0; i<n; i++){
            preSum += arr[i];
            int remove = preSum-target;
            cnt += mpp.getOrDefault(remove, 0);
            mpp.put(preSum, mpp.getOrDefault(preSum, 0) + 1);
        }
        return cnt;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();

        System.out.println("Enter the elements of the array: ");
        int arr[]=new int[n];
        for(int i =0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        System.out.println("Enter the target value: ");
        int target = sc.nextInt();

        // //Call to Q1.2 Sum 
        // int[] result =twoSum(arr, n,target);
        // System.out.println("Indices: " + Arrays.toString(result));

        // //Call to Q2.Longest Consecutive Sequence in an Array
        // System.out.println("Longest Consecutive Sequence: " + longestConsecutive(arr,n));

        // //Call to Q3.Longest subarray with sum K(brute)
        // System.out.println("Length of longest subarray is: " + longestSubarray(arr, n, target));
        // //Call to Q3.Longest subarray with sum K(better)
        // System.out.println("Longest Subarray Length: " + longestSubarray1(arr, n, target));
        // //Call to Q3.Longest subarray with sum K(optimal)
        // System.out.println("Longest Subarray Length: " + longestSubarray2(arr, n, target));


        //Call to Q4.Count subarrays with given sum(brute)
        System.out.println("Number of Subarrays: " + subarraySum(arr, n, target));
        //Call to Q4.Count subarrays with given sum(better)
        System.out.println("Number of Subarrays: " + subarraySum(arr, n, target));
        //Call to Q4.Count subarrays with given sum(optimal)
        System.out.println("Number of Subarrays: " + subarraySum(arr, n, target));
    }
}
