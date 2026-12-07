import java.util.*;
//int arr[]={0,1,3,4,5,6}
//int arr[]={1,3,4,5,6,0}

class Zero{

    static void zero(int[] arr){
        int n=arr.length;
        int i = 0;

        for (int j = 0; j < arr.length; j++) {
            if (arr[j] != 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
            }
        }
    }
}