package banking;

import java.util.Scanner;

public class Bankinginfo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub\
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your bank name:");
		String bankName = sc.nextLine();
		System.out.println("Enter your contactno:");
		long contactNo = sc.nextLong();
		sc.nextLine();
		System.out.println("Enter your email address:");
		String emailAddress = sc.nextLine();
		System.out.println("Enter your bank status");
		boolean activeStatus = sc.nextBoolean();
		System.out.println(bankName);
		System.out.println(contactNo);
		System.out.println(emailAddress);
		System.out.println(activeStatus);

	}

}
