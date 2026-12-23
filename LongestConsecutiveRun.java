import java.util.*;
public class LongestConsecutiveRun{
    public static void main(String[] args){
        int[] arr={100, 4, 200, 1, 3, 2};
        Arrays.sort(arr);
        int count =1;
        int max=0;
        for(int i=1;i<arr.length;i++){
            if((arr[i-1]+1)==arr[i]){
                count++;
            }
            else if((arr[i-1]+1)!=arr[i]){
                count=0;
            }
            else{
                continue;
            }
            if(count>max){
                max=count;
            }
            
        }
        System.out.print(max);
    }
}