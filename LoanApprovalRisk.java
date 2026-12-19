import java.util.*;
public class LoanApprovalRisk{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
       int Annualincome=sc.nextInt();
       int creditScore=sc.nextInt();
       int debtRatio=sc.nextInt();
       if(creditScore<600){
        System.out.print("Loan Rejected");
       }
       else if(creditScore>=750&&debtRatio<=40){
        System.out.print("Loan Approved (Prime 9.0%)");
       }
       else if(creditScore>=600&&creditScore<=759&&debtRatio<=35&&Annualincome>=400000){
        System.out.print("Loan Approved (Standard 11.5%)");
       }
       else{
        System.out.print("Manual Review");

       }
    }
}