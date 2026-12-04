import java.util.*;

public class CopyArray{
    public static void main(String[] args){
        int arr[]={2,3,4,5,6};
        int copy[]=arr.clone();
        System.out.println(Arrays.toString(copy));
    }
}