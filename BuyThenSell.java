import java.util.*;
public class BuyThenSell{
    public static void main(String[] args){
        int[] arr={70, 15, 50, 30, 65, 40};
        int sell=0;
        int buy=0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]-arr[i]>max){
                    max=arr[j]-arr[i];
                    buy=arr[i];
                    sell=arr[j];
                }
            }
        }
        System.out.print("Profit: "+max+" Buy at : "+buy+" sell at : "+sell);
    }
}