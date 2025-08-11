package com.services;

import java.util.Random;

import com.model.Account;
import com.repository.DB;
import com.utils.ScannerUtil;

public class Sbi {
	static DB db = new DB();
	
	private String generateAccountNumber() {
		Random rand = new Random();
	    int randomNumber = 10000 + rand.nextInt(90000); // 10000 to 99999
	     
		return "SBI" + randomNumber;
	}
	public void createAccount() {
		Account ac =new Account();
		System.out.println("Enter Your Deatils : \n Full Name : ");
		ac.setName(ScannerUtil.sc.next());
		System.out.println("Enter Your Adhar Number : ");
		ac.setAdharNo(ScannerUtil.sc.next());
		System.out.println("Enter Your Mobile Number : +91 - ");
		ac.setMobNo(ScannerUtil.sc.next());
		System.out.println("Enter Your Gender (Male, Female, Other) : ");
		ac.setGender(ScannerUtil.sc.next());
		System.out.println("Enter Your Age : ");
		ac.setAge(ScannerUtil.sc.nextInt());
		String accNo = generateAccountNumber();
		ac.setAccNo(accNo);
		db.addUserAccountDetails(ac);
	}
	
	public void displayAllDetails() {
		System.out.println("Enter Your Account Number : ");
		String accNo = ScannerUtil.sc.next();
		Account ac = db.getUser(accNo);
		if(ac!=null) {
			System.out.println("------------------------------------------");
			System.out.println("------------- User All Details ---------------");
			System.out.println("\t\t Name : "+ac.getName());
			System.out.println("\t\t AccountNumber : "+ac.getName());
			System.out.println("\t\t Mobile Number : "+ac.getName());
			System.out.println("\t\t Adhar Number : "+ac.getName());
			System.out.println("\t\t Gender : "+ac.getName());
			System.out.println("\t\t Age : "+ac.getName());
			System.out.println("\t\t Balance : "+ac.getBalance());
			System.out.println("------------------------------------------------");
		}else {
			System.out.println("-------- Account Details Not Found ----------- ");
		}
		System.out.println("-------------------------------------");
	}
	
	public void depositMoney() {
		System.out.println("Enter Your Account Number : ");
		String accNo = ScannerUtil.sc.next();
		Account ac = db.getUser(accNo);
		if(ac != null) {
			System.out.println("Enter Depositing Money : ");
			double money = ScannerUtil.sc.nextDouble();
			ac.setBalance(ac.getBalance() + money);
			System.out.println("\t"+money+" is Deposited");
		}else {
			System.out.println("------ Account is not found -----  ");
		}
		System.out.println("-------------------------------------");
	}
	
	public void withdrawMoney() {
		System.out.println("Enter Your Account Number : ");
		String accNo = ScannerUtil.sc.next();
		System.out.println("Enter Your Name : ");
		String name  = ScannerUtil.sc.next();
		Account ac = db.getUser(accNo);
		if(ac != null && ac.getName().equals(name)) {
			System.out.println("Enter withdraw amount : ");
			double amount = ScannerUtil.sc.nextDouble();
			if(ac.getBalance() >= amount) {
				ac.setBalance(ac.getBalance() - amount);
				System.out.println("\t"+amount +" is withdraw ");
				System.out.println("\t Remaining Balance : "+ac.getBalance());
			}else {
				System.out.println("--------- Insufficient Balance ------- ");
			}
		}else {
			System.out.println("------ Account is not found -----  ");
		}
		System.out.println("-------------------------------------");
	}
	
	public void checkBalance() {
		System.out.println("\t\t Enter your Account Number : ");
		String accNo = ScannerUtil.sc.next();
		Account ac = db.getUser(accNo);
		if(ac != null) {
			System.out.println("\t\t Balance : "+ac.getBalance());
		}else {
			System.out.println("--------- Account Not Found --------");
		}
		
		System.out.println("-------------------------------------");
	}
}
