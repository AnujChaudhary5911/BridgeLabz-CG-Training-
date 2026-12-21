import java.util.*;
public class ScoreConverter{
    public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
       int m1=sc.nextInt();
       int m2=sc.nextInt();
       int m3=sc.nextInt(); 
       double Average=(m1+m2+m3)/3;
       double score=Average/10;
       if(m1<40&&m2<40&&m3<40&&score<4){
        System.out.print("Fail");
       }
       else if(score>8.5){
        System.out.print("First Division with Distinction");
       }else if(score>6){
        System.out.print("First Division");
       }
       else{
        System.out.print("Pass");
       }

    }
}