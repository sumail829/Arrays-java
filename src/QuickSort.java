import java.util.*;

class QuickSort{    //watch pseudocode first to understand

    static int partition(int[] arr,int low,int high){
        int pivot=arr[high];
        int i=low-1;
        for(int j=low;j<=high-1;j++){
            if(arr[j]<pivot){
                i++;
                swap(arr,i,j);
            }
        }

        swap(arr,i+1,high);
        return i+1;


    }

    static void swap(int[] arr,int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;

    }

    static void mergeSort(int[] arr,int low,int high){
        if(low<high) {
            int pi = partition(arr, low, high);

            mergeSort(arr,low,pi-1);
            mergeSort(arr,pi+1,high);


        }


    }

    public static void main(String[] args){

        int[] arr={13,3,12,2,15,5};

        int n=arr.length;
        mergeSort(arr,0,n-1);

        for(int i=0;i<n;i++){
            System.out.println("The sorted arrar is:"+arr[i]);
        }
    }
}