package com.repository;

import java.util.ArrayList;

import com.model.Account;

public class DB {
	public static ArrayList<Account> arr = new ArrayList<>();
	
	public void addUserAccountDetails(Account ac){
		arr.add(ac);
		System.out.println("--------- Account Created SuccessFully --------");
		System.out.println("--------- Your Account Number : "+ac.getAccNo() +"   -----");
		System.out.println("---------------------------------------------------");
	}
	
	public Account getUser(String accNo) {
		for(Account ac : arr) {
			if(ac.getAccNo().equals(accNo)) {
				return ac;
			}
		}
		return null;
	}
	
	
}
