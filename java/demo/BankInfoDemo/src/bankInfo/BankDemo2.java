package bankInfo;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Scanner;

public class BankDemo2 {

	public static void main(String[] args) {
		
		Object[] accountDetails = new Object[8];
		Object[] text = {"Name","Email","ContactNo","Address","Deposit Amount (Min 500Rs)","Account Status","Account Type","CreationTime"};
		LocalDateTime txDateTime= LocalDateTime.now();
		String txType;
		double txAmount=0.0;
		char txStatus='S';
		
		Object[] allTxStatement=new Object[1];
		int txcounter =0;
		LocalDateTime creation;
		char repeatMenu='N';	
		Scanner sc = new Scanner(System.in);
		do {
		System.out.println("Select the choice");
		System.out.println("1. Create Account ");
		System.out.println("2. Withdraw Account");
		System.out.println("3. Deposit Account");
		System.out.println("4. View Statement");
		System.out.println("5. Exit");
		System.out.println("Enter Your Choice");
		
		int option = sc.nextInt();
		sc.nextLine();
		String msg = switch(option) {
		case 1 ->
		{
			
			for(int i=0;i<text.length;i++) {
				if (i==5 || i==7) {
					continue;
				}
				System.out.println("Enter "+text[i]);
				if(i==2) {
					accountDetails[i]=sc.nextLong();sc.nextLine();
				}
				else if (i==4) {
					accountDetails[i]=sc.nextDouble();sc.nextLine();
				}
				else {
				accountDetails[i]=sc.nextLine();
				}
			}
			
			accountDetails[5]="Active";
			creation = LocalDateTime.now();
			accountDetails[7] = creation;
			txDateTime=creation;
			txType="CR";
			txAmount=(double)accountDetails[4];
			txStatus='S';
			
//			txStatement = {txDtaeTime,txType,txAmount,txStatus};
			Object[] txStatement=new Object[4];
			txStatement[0]=txDateTime;
			txStatement[1]=txType;
			txStatement[2]=txAmount;
			txStatement[3]=txStatus;
			txcounter++;
			allTxStatement[txcounter-1]=txStatement;
			System.out.println(Arrays.toString(accountDetails));
		    yield "Account Created Successfully";
		}
		
      
			
		
		case 2 ->{
			System.out.println("enter the amount for withdrawal:");
			txAmount=sc.nextDouble();
			sc.nextLine();
			txType="DR";
			creation=LocalDateTime.now();
			txDateTime=creation;
			
			allTxStatement=Arrays.copyOf(allTxStatement,allTxStatement.length+1);
			Object[] txStatement=new Object[4];
			txStatement[0]=txDateTime;
			txStatement[1]=txType;
			txStatement[2]=txAmount;
			txStatement[3]=txStatus;
			txcounter++;
			
			
			allTxStatement[txcounter-1]=(Object)txStatement;
			
			accountDetails[4]=(double)accountDetails[4]-txAmount;
			System.out.println("accont Balance:"+accountDetails[4]);
			
			yield "Withdraw Money is Successfully";
		}
		
//			System.out.println("Withdraw Money process under construction");
			
		
		case 3 ->{
			System.out.println("enter the amount for deposit:");
			txAmount=sc.nextDouble();
			sc.nextLine();
			txType="CR";
			creation=LocalDateTime.now();
			txDateTime=creation;
			
			allTxStatement=Arrays.copyOf(allTxStatement,allTxStatement.length+1);
			Object[] txStatement=new Object[4];
			txStatement[0]=txDateTime;
			txStatement[1]=txType;
			txStatement[2]=txAmount;
			txStatement[3]=txStatus;
			txcounter++;
			
			
			allTxStatement[txcounter-1]=(Object)txStatement;
			
			accountDetails[4]=(double)accountDetails[4]+txAmount;
			System.out.println("accont Balance:"+accountDetails[4]);
			yield "Deposit Money is Successfully";
		}
			
		
		case 4 ->{
			System.out.println(Arrays.deepToString(allTxStatement));
			yield"showing statement of the account";
		}
		
//			System.out.println("view Statement process under construction");
			
		
		
		case 5 ->
		{
			System.exit(0);
			yield "System Exit";
			
		}
		default ->"Invalid Input : Try Again";
		
//			System.out.println("Invalid Input : Try Again");
		
		};
		
		System.out.println(msg);
		System.out.println("do u wish to continue (Y/N):");
		repeatMenu = (char) sc.nextLine().toUpperCase().charAt(0);
		}
		while(repeatMenu=='Y');
	

	}

}
