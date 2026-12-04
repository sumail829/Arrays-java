import java.util.*;

public class CompareArray{
    public static void main(String[] args){
        int arr1[]={1,2,3,4,5};
        int arr2[]={1,2,3,4,5};
        if(arr1.length!=arr2.length){
            System.out.println("Not same");
            return;
        }
        int count=0;
        for(int i=0,j=0;i<arr1.length-1;i++,j++){
            if(arr1[i]==arr2[i]){
               count++;
            }
            else {
                System.out.println("different array");
            }

        }
        if(count==arr1.length-1){
            System.out.println("same array");
        }
    }
}