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

    //Q1.Longest Substring Without Repeating Character(better)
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

    //Q1.Longest Substring Without Repeating Character(optimal)
    public static int lengthOfLongestSubstring2(String s){
        int hash[]=new int[256];
        int n=s.length();
        int l=0;
        int r=0;
        int maxLen=0;

        while(r<n){
            if(hash[s.charAt(r)]!=-1){
                if(hash[s.charAt(r)]>=l){
                    l=hash[s.charAt(r)]+1;  
                }
            }
            int len=r-l+1;
            maxLen=Math.max(len,maxLen);

            hash[s.charAt(r)] = r;
            r++;
        }
        return maxLen;
    }

    //Q2.Maximum Points You Can Obtain from Cards
    public static int maxScore(int[] cardPoints, int k, int n){
        int lSum=0;
        int rSum=0;
        int maxSum=0;

        for(int i=0;i<k;i++){
            lSum=lSum+cardPoints[i];
            maxSum=lSum;
        }

        int rightInd=n-1;
        for(int i=k-1;i>=0;i--){
            lSum=lSum-cardPoints[i];
            rSum=rSum+cardPoints[rightInd];
            rightInd=rightInd-1;

            maxSum=Math.max(maxSum,lSum+rSum);
        }
        return maxSum;
    }

    //Q3.Max Consecutive Ones III(brute)
    public static int maxConsecutiveOnes(int arr[], int n, int k){
        int maxLen=0;
        for(int i=0;i<n;i++){
            int zeros=0;
            for(int j=i;j<n;j++){
                if(arr[j]==0){
                    zeros++;
                }
                if(zeros<=k){
                    int len=j-i+1;
                    maxLen=Math.max(len,maxLen);
                }else{
                    break;
                }
            }
        }
        return maxLen;
    }

    //Q3.Max Consecutive Ones III(better)
    public static int maxConsecutiveOnes1(int arr[], int n, int k){
        int maxLen=0;
        int l=0;
        int r=0;
        int zeros=0;
        while(r<n){
            if(arr[r]==0){
                zeros++;
            }
            while(zeros>k){
                if(arr[l]==0){
                    zeros--;
                    
                }
                l++;
            }
            if(zeros<=k){
                int len=r-l+1;
                maxLen=Math.max(len,maxLen);
            }
            r++;
        }
        return maxLen;
    }

    //Q3.Max Consecutive Ones III(optimal)
    public static int maxConsecutiveOnes2(int arr[], int n, int k){
        int maxLen=0;
        int l=0;
        int r=0;
        int zeros=0;
        while(r<n){
            if(arr[r]==0){
                zeros++;
            }
            if(zeros>k){
                zeros--;
            }
            l++;
            if(zeros<=k){
                int len=r-l+1;
                maxLen=Math.max(len,maxLen);
            }
            r++;
        }
        return maxLen;
    }

    //Q4.Longest Repeating Character Replacement(brute)
    public static int characterReplacement(String s, int k, int n){
        int maxLen=0;
        for(int i=0;i<n;i++){
            int hash[]=new int [26];
            int maxf=0;

            for(int j=i;j<n;j++){
                hash[s.charAt(j)-'A']++;
                maxf=Math.max(maxf, hash[s.charAt(j)-'A']);
                int changes=(j-i+1)-maxf;
                if(changes<=k){
                    maxLen=Math.max(maxLen,j-i+1);
                }else{
                    break;
                }
            }
        }
        return maxLen;
    }

    //Q4.Longest Repeating Character Replacement(better)
    public static int characterReplacement1(String s, int n, int k){
        int left=0;
        int right=0;
        int maxLen=0;
        int maxF=0;
        // HashMap<Character, Integer> hash=new HashMap<>();
        int hash[]=new int[26];

        while(right<n){
            hash[s.charAt(right)-'A']++;
            maxF=Math.max(maxF,hash[s.charAt(right)-'A']);
            while((right-left+1)-maxF>k){
                hash[s.charAt(left)-'A']--;
                left++;
                maxF=0;
                for(int i =0;i<26;i++){
                    maxF=Math.max(maxF, hash[i]);
                }

            }
            int len = right - left + 1;
            maxLen=Math.max(maxLen,len);

            right++;
        }
        return maxLen;
    }

    //Q4.Longest Repeating Character Replacement(better)
    public static int characterReplacement2(String s, int n, int k){
        int left=0;
        int right=0;
        int maxLen=0;
        int maxF=0;
        int hash[]=new int[26];

        while(right<n){
            hash[s.charAt(right)-'A']++;
            maxF=Math.max(maxF,hash[s.charAt(right)-'A']);
            if((right-left+1)-maxF>k){
                hash[s.charAt(left)-'A']--;
                left++;
                maxF=0;
                for(int i =0;i<26;i++){
                    maxF=Math.max(maxF, hash[i]);
                }

            }
            int len = right - left + 1;
            maxLen=Math.max(maxLen,len);

            right++;
        }
        return maxLen;
    }

    //Q5.Longest Substring With At Most K Distinct Characters(brute)
    public static int kDistinctChar(String s, int k, int n){
        int maxLen=0;
        HashMap<Character, Integer> mpp=new HashMap<>();

        for(int i =0;i<n;i++){
            mpp.clear();
            for(int j=i;j<n;j++){
                mpp.put(s.charAt(j), mpp.getOrDefault(s.charAt(j), 0) + 1);
                if(mpp.size()<=k){
                    maxLen=Math.max(maxLen,j-i+1); 
                }else{
                    break;
                }
            }
        }
        return maxLen;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // System.out.println("Enter the string: ");
        // String s=sc.next();

        // //Call to //Q1.Longest Substring Without Repeating Character(brute)
        // System.out.println("Maximum substring length: " + lengthOfLongestSubstring(s));
        // //Call to //Q1.Longest Substring Without Repeating Character(better)
        // System.out.println("Maximum substring length: " + lengthOfLongestSubstring1(s));
        // //Call to //Q1.Longest Substring Without Repeating Character(optimal)
        // System.out.println("Maximum substring length: " + lengthOfLongestSubstring2(s));

        // //Call to Q2.Maximum Points You Can Obtain from Cards
        // System.out.print("Enter the size of the array: ");
        // int n=sc.nextInt();
        // System.out.print("Enter the elements in the array: ");
        // int cardPoints[]=new int[n];
        // for(int i=0;i<n;i++){
        //     cardPoints[i]=sc.nextInt();
        // }
        // System.out.println("Enter the value of k: ");
        // int k = sc.nextInt();
        // System.out.println("Maximum points: " + maxScore(cardPoints, k, n));

        // //Call to Q3.Max Consecutive Ones III(brute)
        // System.out.print("Enter the size of the array: ");
        // int n=sc.nextInt();
        // System.out.print("Enter the elements in the array: ");
        // int arr[]= new int[n];
        // for(int i=0;i<n;i++){
        //     arr[i]=sc.nextInt();
        // }
        // System.out.print("enter the value of k: ");
        // int k =sc.nextInt();
        // System.out.println("Maximum consecutive length is: " + maxConsecutiveOnes(arr, n, k));
        // //Call to Q3.Max Consecutive Ones III(better)
        // System.out.println("Maximum consecutive length is: " + maxConsecutiveOnes1(arr, n, k));
        // //Call to Q3.Max Consecutive Ones III(optimal)
        // System.out.println("Maximum consecutive length is: " + maxConsecutiveOnes1(arr, n, k));

        //Call to Q4.Longest Repeating Character Replacement(brute)
        System.out.print("Enter the string: ");
        String s = sc.nextLine();

        System.out.print("Enter the value of k: ");
        int k = sc.nextInt();

        int n = s.length();

        // System.out.println("Maximum length: " + characterReplacement(s, k, n));
        // //Call to Q4.Longest Repeating Character Replacement(better)
        // System.out.println("Maximum length: " + characterReplacement1(s, n, k));
        // //Call to Q4.Longest Repeating Character Replacement(optimal)
        // System.out.println("Maximum length: " + characterReplacement2(s, n, k));

        //Call to Q5.Longest Substring With At Most K Distinct Characters(brute)
        System.out.println("Maximum length with k distinct characters: " + kDistinctChar(s, k, n));
    }
}
