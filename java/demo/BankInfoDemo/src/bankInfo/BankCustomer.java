package bankInfo;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Scanner;

public class BankCustomer { // access specifier

	// customer personal detail properties
	private String customerName;
	private String customerEmail;
	private long customerContact;

	// customer account detail properties
	
	private long accountID;
	private String accountType; // SB,CA
	private String accountStatus="Active"; // Active,InActive,Blocked,Expired
	private double accountBalance;
	private LocalDateTime accountCreatedAt;

	// static account counter variable
	static long accountCounter = 0;
	long txCounter=0;
	Object[] allTransaction = new Object[1];
	BaankTransaction txObj=new BaankTransaction();
	long txRecordID;
	
	

	// customer account creation process
	// access_specifier return_type method_name(parameter_list)
	// retrun_type -> either data type or void

	Scanner sc = new Scanner(System.in);

	public long addAccount() {
		// personal detail
		System.out.println("Enter Your Name:");
		customerName = sc.nextLine();
		System.out.println("Enter Your Email:");
		customerEmail = sc.nextLine();
		System.out.println("Enter Your Contact No:");
		customerContact = sc.nextLong();
		sc.nextLine();

		// account detail
		System.out.println("Enter Your Account Type(SB/CA):");
		accountType = sc.nextLine();
		System.out.println("Enter Your Deposit Ammount:");
		accountBalance = sc.nextDouble();
		sc.nextLine();

		// account creation date and time
		accountCreatedAt = LocalDateTime.now();

		// increment the counter and initialize the account id
		accountID = ++accountCounter;
		txRecordID=txObj.addTransaction(accountID,accountBalance);
//		txCounter = txRecordID;
		++txCounter;
		allTransaction[(int)txCounter-1]=txObj;
		System.out.println(Arrays.toString(allTransaction));
		return accountID;
	}
	public double getAccountBalance() {
		return accountBalance;
	}

	public void setAccountBalance(double amount,String type) {
		if(type=="CR") {
			this.accountBalance = accountBalance+amount;
		}
		else {
		this.accountBalance = accountBalance-amount;
		}
	}

	@Override
	public String toString() {
		return "BankCustomer [customerName=" + customerName + ", customerEmail=" + customerEmail + ", customerContact="
				+ customerContact + ", accountID=" + accountID + ", accountType=" + accountType + ", accountStatus="
				+ accountStatus + ", accountBalance=" + accountBalance + ", accountCreatedAt=" + accountCreatedAt + "]";
	}


	

}
