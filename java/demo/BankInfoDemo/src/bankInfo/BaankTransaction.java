package bankInfo;

import java.time.LocalDateTime;
import java.util.Scanner;

public class BaankTransaction {
	private static long txCounter=0;
	private long txID=0;
	private long accID;
	private LocalDateTime txDateTime;
	private String txType;
	private double txAmmount;
	private char txStatus='S';
	
	public BaankTransaction addTransaction(String type,long id)
	{
		BaankTransaction txObj=new BaankTransaction();
		txObj.txID=++txCounter;
		Scanner sc = new Scanner(System.in);
		
		String txprint = (type=="CR")?"Deposit":"Withdrawl";
		
		System.out.println("Enter "+txprint+"Ammount:");
		txObj.txAmmount= sc.nextDouble();
		sc.nextLine();
	
		
		txObj.txType=type;
		txObj.txDateTime=LocalDateTime.now();
		txObj.txStatus='S';
		
		
		txObj.accID=id;
		
		
		
		return txObj;
	}
	
	public long addTransaction(long ID, double ammount)
	{
		++txCounter;
		txType="CR";
		txID=txCounter;
		txDateTime=LocalDateTime.now();
		txStatus='S';
		txAmmount=ammount;
		accID=ID;
		
		return txID;
	}

	@Override
	public String toString() {
		return "BaankTransaction [txID=" + txID + ", accID=" + accID + ", txDateTime=" + txDateTime + ", txType="
				+ txType + ", txAmmount=" + txAmmount + ", txStatus=" + txStatus + "]";
	}

	public double getTxAmmount() {
		return txAmmount;
	}

	public void setTxAmmount(double txAmmount) {
		this.txAmmount = txAmmount;
	}
	

}
