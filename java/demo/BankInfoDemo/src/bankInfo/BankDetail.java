package bankInfo;

public class BankDetail {
	String bankName;
	long contactNO;
	String emailAddress;
	String bankAddress;
	String gstNo;
	double sharePrice;
	
	public BankDetail(){
		bankName="Union Bank";
		contactNO= 9977553311l;
		emailAddress="a@gmail.com";
		bankAddress="dadar";
		gstNo="	07DDIPA9391G1ZC";
		sharePrice=897.55;
		
		
	}
	public BankDetail(String bName,long cNo,String email,String address,String gstid,double price)
	{
		bankName=bName;
		contactNO= cNo;
		emailAddress=email;
		bankAddress=address;
		gstNo=gstid;
		sharePrice=price;		
	}

}
