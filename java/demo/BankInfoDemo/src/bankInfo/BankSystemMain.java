package bankInfo;

import java.util.Scanner;

public class BankSystemMain {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Bank Name:");
		String name = sc.nextLine();
		System.out.println("Enter ContactNo:");
		long contact = sc .nextLong();
		sc.nextLine();
		System.out.println("Enter Email Address:");
		String em = sc.nextLine();
		System.out.println("Enter Bank adresss:");
		String addr = sc.nextLine();
		System.out.println("Enter GSt No:");
		String gid = sc.nextLine();
		System.out.println("Enter Share Price:");
		Double price  = sc .nextDouble();
		
		
		
	
		BankDetail b = new BankDetail(name,contact,em,addr,gid,price);
		System.out.println(b.bankName);
		System.out.println(b.contactNO);
		System.out.println(b.sharePrice);
	}

}
