import java.util.*;
public class MinimumCoinBreakDown{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int amount=sc.nextInt();
        int paid=sc.nextInt();
        int change=paid-amount;
        System.out.println("change: "+change);
          Boolean first=true;
         int remaining=change;
        int[] coins={500,500, 200, 100, 50, 20, 10, 5, 2, 1};
        for(int note:coins){
       int count=remaining/note;
       remaining=remaining%note;
       if(count>0){
        if(!first){
            System.out.print(" | ");
        }
        System.out.print(note+" x "+count);
            first=false;
       }
        }
        System.out.println();
        sc.close();
    }
}