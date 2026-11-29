package BankingSystem;

import java.util.Scanner;

class Main{
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);
        BankAccountDAO dao=new BankAccountDAO();

        System.out.print("Enter Account ID: ");
        int accountId=sc.nextInt();

        dao.searchAccount(accountId);

        System.out.print("Enter Deposit Amount: ");
        double depositAmount=sc.nextDouble();

        dao.deposit(accountId,depositAmount);

        System.out.println("After Deposit");
        dao.searchAccount(accountId);

        System.out.print("Enter Withdrawal Amount: ");
        double withdrawAmount=sc.nextDouble();

        dao.withdraw(accountId,withdrawAmount);

        System.out.println("After Withdrawal");
        dao.searchAccount(accountId);
    }
}