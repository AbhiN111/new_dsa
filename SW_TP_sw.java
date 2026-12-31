import java.util.*;

public class SW_TP_sw {
    //Q1.Longest Substring Without Repeating Character(brute)
    public static int lengthOfLongestSubstring(String s){
        int n= s.length();
        int len=0;
        for(int i=0;i<n;i++){
            String sub= "";
            for(int j=i;j<n;j++){
                if(sub.contains(String.valueOf(s.charAt(j)))){
                    break;
                }

                sub =sub+s.charAt(j);

                len=Math.max(len, sub.length());
            }
        }
        return len;
    }

    //Q1.
    //Q1.Longest Substring Without Repeating Character(brute)
    public static int lengthOfLongestSubstring1(String s){
        int n= s.length();
        int maxLen=0;
        for(int i=0;i<n;i++){
            HashSet<Character> hs = new HashSet<>();
            for(int j=i;j<n;j++){
                if(hs.contains(s.charAt(j))){
                    break;
                }

                hs.add(s.charAt(j));

                int len=j-i+1;

                maxLen=Math.max(len, maxLen);
            }
        }
        return maxLen;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string: ");
        String s=sc.next();

        //Call to //Q1.Longest Substring Without Repeating Character(brute)
        System.out.println("Maximum substring length: " + lengthOfLongestSubstring(s));
        //Call to //Q1.Longest Substring Without Repeating Character(brute)
        System.out.println("Maximum substring length: " + lengthOfLongestSubstring1(s));
    }
}
