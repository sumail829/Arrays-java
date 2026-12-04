import java.util.*;

public class BubbleSort{
    public static void main(String[] args){
        int arr[]={3,25,9,55,44,33,66,24,7};
        int num[]={2,54,57,3,4,34,2,64,22};
        Arrays.sort(num);
        System.out.println(Arrays.toString(num));
        int temp=0;
        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-1-i;j++){
                if(arr[j]>arr[j+1]){
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;

                }

            }
        }
        System.out.println(Arrays.toString(arr));
    }
}