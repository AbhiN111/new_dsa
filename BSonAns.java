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

    public static void main(String[] args) {
        Scanner  sc= new Scanner(System.in);

        System.out.print("Enter the value of n: ");
        int n=sc.nextInt();

        System.out.print("Enter the value of m: ");
        int m = sc.nextInt();

        System.out.println("Nth root is: "+ nthRoot(n, m));
    }
    
}
