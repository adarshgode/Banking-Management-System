package com.client;

import com.services.Sbi;
import com.utils.ScannerUtil;

public class Test {
    static Sbi sbi = new Sbi();

    public static void main(String[] args) {
        System.out.println("--------------- Welcome to SBI --------------");

        while (true) {
            System.out.println(
                "\t\tEnter Your Choice\n" +
                "\t\t1: Create Account\n" +
                "\t\t2: Display All Details of Account\n" +
                "\t\t3: Deposit Money\n" +
                "\t\t4: Withdraw Money\n" +
                "\t\t5: Check Balance\n" +
                "\t\t6: Exit"
            );

            int choice = ScannerUtil.sc.nextInt();

            switch (choice) {
                case 1: sbi.createAccount(); break;
                case 2: sbi.displayAllDetails(); break;
                case 3: sbi.depositMoney(); break;
                case 4: sbi.withdrawMoney(); break;
                case 5: sbi.checkBalance(); break;
                case 6:
                    System.out.println("--------- Thanks For Using SBI --------");
                    System.exit(0);
                default:
                    System.out.println("----- Invalid Choice ------");
            }
        }
    }
}
