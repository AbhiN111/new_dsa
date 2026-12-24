import java.util.*;

public class arraysTP {
    //Q1. Sort an array of 0's 1's and 2's(better)
    public static void sortNum(int arr[], int n){
        int cnt1=0;
        int cnt2=0;
        int cnt3 =0;

        for(int i =0; i<n;i++){
            if(arr[i]==0) cnt1++;
            if(arr[i]==1) cnt2++;
            if(arr[i]==2) cnt3++;
        }

        for(int i=0; i<cnt1; i++){
            arr[i]=0;
        }
        for(int i=cnt1; i<cnt1+cnt2; i++){
            arr[i]=1;
        }
        for(int i=cnt1+cnt2; i<n; i++){
            arr[i]=2;
        }
    }

    //Q1. Sort an array of 0's 1's and 2's(optimal)
    public static void sortNum1(int arr[], int n){
        int low =0;
        int mid=0;
        int high=n-1;

        while(mid<=high){
            if(arr[mid]==0){
                int temp = arr[low];
                arr[low]= arr[mid];
                arr[mid]=temp;
                low++;
                mid++;
            }
            else if(arr[mid]==1){
                mid++;
            }
            else{
                int temp=arr[mid];
                arr[mid]=arr[high];
                arr[high]=temp;
                high--;
            }
        }
    }

    //Q2. 3 Sum(brute)
    public static List<List<Integer>> triplet(int arr[], int n){
        Set<List<Integer>> st= new HashSet<>();

        for(int i =0; i<n; i++){
            for(int j =i+1;j<n;j++){
                for(int k=j+1;k<n;k++){
                    if(arr[i]+arr[j]+arr[k]==0){
                        List<Integer> temp= Arrays.asList(arr[i], arr[j],arr[k]);
                        Collections.sort(temp);
                        st.add(temp);
                    }
                }
            }
        }
        List<List<Integer>> ans = new ArrayList<>(st);
        return ans;
    }

    //Q2. 3 Sum(better)
    public static List<List<Integer>> triplet1(int arr[], int n){
        Set<List<Integer>> st= new HashSet<>();

        for(int i =0; i<n; i++){
            Set<Integer> hashset= new HashSet<>();
            for(int j =i+1;j<n;j++){
                int third = -(arr[i]+arr[j]);
                if(hashset.contains(third)){
                    List<Integer> temp = Arrays.asList(arr[i], arr[j], third);
                    Collections.sort(temp);
                    st.add(temp);
                }
                hashset.add(arr[j]);
            }
        }
        List<List<Integer>> ans = new ArrayList<>(st);
        return ans;
    }

    //Q2.3 Sum(optimal)
    public static List<List<Integer>> triplet2(int arr[], int n) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(arr);

        for(int i =0; i<n ;i++){
            if(i>0  && arr[i] == arr[i-1]) continue;
            
            int j = i+1;
            int k = n-1;

            while (j<k){
                int sum = arr[i]+ arr[j]+ arr[k];
                if(sum<0){
                    j++;
                }else if(sum>0){
                    k--;
                }else{
                    List<Integer> temp = new ArrayList<>();
                    temp.add(arr[i]);
                    temp.add(arr[j]);
                    temp.add(arr[k]);
                    ans.add(temp);
                    j++;
                    k--;
                    while(j<k && arr[j] == arr[j-1])
                        j++;
                    while(j<k && arr[k] == arr[k+1])
                        k--;
                }
            }
        }
        return ans;
    }

    //Q3.Next Permutation
    public static void nextPermutation(int arr[], int n){
        int ind=-1;

        for(int i =n-2; i>=0;i--){
            if(arr[i]<arr[i+1]){
                ind=i;
                break;
            }
        }

        if(ind==-1){
            reverse(arr, 0, n-1);
            return;
        }

        for(int i=n-1; i>ind; i--){
            if(arr[i]>arr[ind]){
                int temp=arr[i];
                arr[i]=arr[ind];
                arr[ind]=temp;
                break;
            }
        }
        reverse(arr, ind+1, n-1);
    }
    //continue
    public static void reverse(int arr[], int start, int end){
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;

            start++;
            end--;
        }
    }

    //Q4.4 Sum(brute)
    public static List<List<Integer>> fourSum(int arr[], int n, int target){
        Set<List<Integer>> st= new HashSet<>();

        for(int i =0;i<n;i++){
            for(int j=i+1;j<n;j++){
                for(int k=j+1;k<n;k++){
                    for(int l=k+1;l<n;l++){
                        long sum=arr[i]+arr[j]+arr[k]+arr[l];
                        if(sum==target){
                            List<Integer> temp=Arrays.asList(arr[i], arr[j], arr[k], arr[l]);
                            Collections.sort(temp);
                            st.add(temp);
                        }
                    }
                }
            }
        }
        List<List<Integer>> ans = new ArrayList<>(st);
        return ans;
    }

    //Q4.4 Sum(better)
    public static List<List<Integer>> fourSum1(int arr[], int n, int target){
        Set<List<Integer>> st= new HashSet<>();

        for(int i =0;i<n;i++){
            for(int j=i+1;j<n;j++){
                Set<Integer> hashset= new HashSet<>();
                for(int k=j+1;k<n;k++){
                     int last = target-(arr[i]+arr[j]+arr[k]);
                    if(hashset.contains(last)){
                        List<Integer> temp = Arrays.asList(arr[i], arr[j],arr[k], last);
                        Collections.sort(temp);
                        st.add(temp);
                    }
                    hashset.add(arr[k]);  
                }
            }
        }
        List<List<Integer>> ans = new ArrayList<>(st);
        return ans;
    }

    //Q4.4 Sum(Optimal)
    public static List<List<Integer>> fourSum2(int arr[], int n, int target){
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(arr);

        for(int i=0; i<n;i++){
            for(int j=i+1;i<n;i++){

                int k=j+1;
                int l=n-1;

                while (k<l){
                    int sum = arr[i]+ arr[j]+ arr[k]+ arr[l];
                    if(sum<0){
                        k++;
                    }else if(sum>0){
                        l--;
                    }else{
                        List<Integer> temp = new ArrayList<>();
                        temp.add(arr[i]);
                        temp.add(arr[j]);
                        temp.add(arr[k]);
                        temp.add(arr[l]);
                        ans.add(temp);
                        j++;
                        k--;
                        while(k<l && arr[k] == arr[k-1])
                            k++;
                        while(k<l && arr[l] == arr[l+1])
                            l--;
                    }
                }
            }
        }
        return ans;
    }

    //Q5.Merge two sorted arrays without extra space(brute)
    public static void merge(int arr[], int n, int m, int arr2[]){
        int left=0;
        int right=0;
        int ind=0;
        int arr3[]= new int[n+m];

        while(left<n && right<m){
            if(arr[left]<=arr2[right]){
                arr3[ind]=arr[left];
                ind++;
                left++;
            }else{
                arr3[ind]=arr2[right];
                ind++;
                right++;
            }
        }

        while(left<n){
            arr3[ind++]=arr[left++];
        }

        while(right<m){
            arr3[ind++]=arr2[right++];
        }

        for(int i =0;i<n+m;i++){
            if(i<n){
                arr[i]=arr3[i];
            }else{
                arr2[i-n]=arr3[i];
            }
        }
    }

    //Q5.Merge two sorted arrays without extra space(better)
    public static void merge1(int arr[], int n, int m, int arr2[]){
        int left=n-1;
        int right=0;

        while(left>=0 && right<m){
            if(arr[left]>arr2[right]){
                int temp= arr[left];
                arr[left]=arr2[right];
                arr2[right]=temp;
                left--;
                right++;
            }else{
                break;
            }
        }
        Arrays.sort(arr);
        Arrays.sort(arr2);
    }

    //Q6.Trapping Rainwater(brute)
    public static int trap(int arr[], int n){
        int total=0;

        int prefixMax[]=new int[n];
        int suffixMax[]=new int[n];

        prefixMax[0]=arr[0];
        for(int i=1;i<n;i++){
            prefixMax[i] = Math.max(prefixMax[i - 1], arr[i]);
        }

        suffixMax[n-1]=arr[n-1];
        for(int i=n-2;i>0;i--){
            suffixMax[i] = Math.max(suffixMax[i + 1], arr[i]);
        }

        for(int i=0;i<n;i++){
            int leftMax=prefixMax[i];
            int rightMax= suffixMax[i];
            if(arr[i]<leftMax && arr[i]<rightMax){
                total += Math.min(leftMax, rightMax)-arr[i];
            }
        }
        return total;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int n= sc.nextInt();

        System.out.print("Enter the elements of array: ");
        int arr[] = new int[n];
        for(int i =0; i<n; i++){
            arr[i]=sc.nextInt();
        }

        

        // //Call to Q1. Sort an array of 0's 1's and 2's(better)
        // sortNum(arr, n);
        // System.out.println("Sorted array: " + Arrays.toString(arr));
        // //Call to Q1. Sort an array of 0's 1's and 2's(optimal)
        // sortNum1(arr, n);
        // System.out.println("Sorted array: " + Arrays.toString(arr));

        // //Call to Q2. 3 Sum(brute)
        // System.out.println("Triplets: " + triplet(arr, n));
        // //Call to Q2. 3 Sum(better)
        // System.out.println("Triplets: " + triplet1(arr, n));
        // //Call to Q2. 3 Sum(optimal)
        // System.out.println("Triplets: " + triplet2(arr, n));

        // //Call to Q3. Next permutation
        // nextPermutation(arr, n);
        // System.out.println("Next Permutation: " + Arrays.toString(arr));

        // //Call to Q4. 4 sum(brute)
        // System.out.print("Enter target: ");
        // int target = sc.nextInt();
        // System.out.println("Quadruplets: " + fourSum(arr, n, target));
        // //Call to Q4. 4 sum(better)
        // System.out.println("Quadruplets: " + fourSum(arr, n, target));
        // //Call to Q4. 4 sum(optimal)
        // System.out.println("Quadruplets: " + fourSum(arr, n, target));

        // //Call to Q5.Merge two sorted arrays without extra space(brute)
        // System.out.print("Enter size of second array: ");
        // int m = sc.nextInt();

        // int arr2[] = new int[m];
        // System.out.print("Enter second sorted array:");
        // for (int i = 0; i < m; i++) {
        //     arr2[i] = sc.nextInt();
        // }

        // merge(arr, n, m, arr2);
        // System.out.println("First array: " + Arrays.toString(arr));
        // System.out.println("Second array: " + Arrays.toString(arr2));
        // //Call to Q5.Merge two sorted arrays without extra space(better)
        // merge1(arr, n, m, arr2);
        // System.out.println("First array: " + Arrays.toString(arr));
        // System.out.println("Second array: " + Arrays.toString(arr2));

        //Q6.Trapping rainwater(brute)
        System.out.println("Trapped Rainwater: " + trap(arr, n));

        sc.close();
    }
}
