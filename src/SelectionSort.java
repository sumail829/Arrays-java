import java.util.*;

class SelectionSort{

    static void sort(int[] arr){
        int n=arr.length;

        for(int i=0;i<n-1;i++){

            int min_ind=i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[min_ind]){
                    min_ind=j;
                }
                int temp=arr[i];
                arr[i]=arr[min_ind];
                arr[min_ind]=temp;
            }
        }
    }
        static void printArr(int[] arr){
            for( int val: arr){
                System.out.println(val+" ");
            }

        }

        public static void main(String[] args){
        int[] arr={21,3,44,2,55,6};
        System.out.println("Original array");
        printArr(arr);
        sort(arr);
        System.out.println("Sorted array");
        printArr(arr);
        }
}