import java.util.*;
public class MaxProfit{
    public static void main(String[] args){
        int arr[]={-2, 1, -3, 4, -1, 2, 1, -5};
        int count=0;
        int max=Integer.MIN_VALUE;
       for (int i = 0; i < arr.length; i++) {
              count += arr[i];
           if (max < count) {
               max = count;
    }
           if (count < 0) {
              count = 0;
    }
}
        System.out.print(max);
    }
}