import java.util.*;
public class EnergyModeSelector{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String season=sc.next();
        int temp=sc.nextInt();
        String SeasonName="";
        if(season.equals("S")){
            SeasonName="Summer";
            if(temp>28){
                System.out.print(SeasonName+" - High Cool");
            }
            else if(temp>=23&&temp<=28){
                System.out.print(SeasonName+" Eco Heat");
            }
            else{
                System.out.print(SeasonName+" - Fan Only");
            }
        }
        else if(season.equals("W")){
            SeasonName="Winter";
            if(temp<16){
                System.out.print(SeasonName+" - High Heat");

            }
            else if(temp>16&&temp<=22){
                System.out.print(SeasonName+" - Eco Heat");
            }
            else{
                System.out.print(SeasonName+" - Fan Only");
            }

        }
        else{
            System.out.print("Invalid Season");
        }
    }
}