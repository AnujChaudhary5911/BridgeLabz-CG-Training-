import java.util.*;
public class TrainArrival{
    public  static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int duration=sc.nextInt();
        int arrivalHour=sc.nextInt();
        int arrivalMinute=sc.nextInt();
        int totalTimeInMin=arrivalHour*60+arrivalMinute;
        int Total=totalTimeInMin+duration;
        int days=Total/1440;
          Total=Total%1440;
        int hours=Total/60;
        int minutes=Total%60;  
        System.out.print("("+hours+":"+minutes+")"+"(+"+days+")"); 

    }
}