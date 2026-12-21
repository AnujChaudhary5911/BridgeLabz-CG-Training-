import java.util.*;
public class CommercialBill{
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    double kl=sc.nextDouble();
    double bill=0;
    if(kl<=20){
        bill=kl*15;
    }
    else if(kl<=50){
        bill=300+(kl-20)*28;
    }
    else{
        bill=1140+(kl-50)*42;
    }
    double levy=(kl>60)?bill*0.12:0;
    double rebate=(kl<15)?100:0;
    double total=Math.max(0,bill+levy-rebate);
    System.out.print("Usage charge: Rs"+bill+"| Levy/rebate: Rs"+(levy>0?levy: - rebate)+"|Total: Rs"+total);

    }
}