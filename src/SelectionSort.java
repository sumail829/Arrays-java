import java.util.*;

class SelectionSort{

    static void sort(int[] arr){
        int n=arr.length;
                                                                                    // arr={14,3,15,5,16,6}
        for(int i=0;i<n-1;i++){

            int min_ind=i;                                                      //min_ind=0;
            for(int j=i+1;j<n;j++) {                                             //j=1
                if (arr[j] < arr[min_ind]) {                                    //3<14   true
                    min_ind = j;                                              //min_ind=1
                }
            }
                int temp=arr[i];                                            //temp=14
                arr[i]=arr[min_ind];                                        //arr[i]=3
                arr[min_ind]=temp;                                          //arr[min_ind]=14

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