import java.util.*;

//int[] arr=[2,3,4,5,6,7]
//target=10

class TwoSum{
    static void twoSum(int[] arr,int target){
        int n=arr.length;
        int left=0;

         int right=n-1;

        while (left < right) {

            int sum = arr[left] + arr[right];

            if (sum == target) {
                System.out.println("Target found:"+arr[left]+"and"+arr[right]);
                return;
            }
            else if (sum < target) {
                left++;
            }
            else {
                right--;
            }

        }
    }

    public static void main(String[] args){
        int[] arr={1,2,3,4,5,6};
        int target=10;
        twoSum(arr,target);
    }
}