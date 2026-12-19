import java.util.*;
public class RootsNatureAndValueFinder{
public static void main(String[] args){
      Scanner sc=new Scanner(System.in);
      int a=sc.nextInt();
      int b=sc.nextInt();
      int c=sc.nextInt();
        int d=b*b-4*a*c;
        if(d<0){
            System.out.print("complex (No Real Roots)");
        }
        else if(d==0){
            int root1=(-b)/(2*a);
            System.out.print("Real and Equal Roots: "+root1);
        }else{
            double root1=(-b+Math.sqrt(d))/(2*a);
            double root2=(-b-Math.sqrt(d))/(2*a);
            System.out.print("Real and Distinct Roots: "+root1+" and "+root2);
        }

    }
}