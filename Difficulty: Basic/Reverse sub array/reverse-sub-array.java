// User function Template for Java

class Solution {
    public static ArrayList<Integer> reverseSubArray(ArrayList<Integer> arr, int l,
                                                     int r) {
        int left = l-1;
        int right= r-1;
        
        while(left<right){
            
             int temp = arr.get(right);
             arr.set(right, arr.get(left));
             arr.set(left, temp);
             left++;
             right--;
        }
        
        return arr;
    }
}