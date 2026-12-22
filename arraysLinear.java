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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the array: ");
        int n= sc.nextInt();

        int arr[]= new int[n];

        System.out.println("Enter array elements: ");
        for(int i =0; i<n; i++){
            arr[i]= sc.nextInt();
        }

        //Q1.Call to Majority Element-I(brute)
        int result = majorityElement(arr, n);
        System.out.println("Majority Element: " + result);

        int res= majorityElement1(arr, n);
        System.out.println("Majority Element: " + res);

        sc.close();
    }
}
