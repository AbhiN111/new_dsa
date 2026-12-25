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

        int[] result =twoSum(arr, n,target);

        System.out.println("Indices: " + Arrays.toString(result));
    }
}
