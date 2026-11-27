package bankInfo;

class DemoB extends DemoA{
	int num3 =30;
	@Override
	void message ()
	{
		super.message();
		System.out.println("welcome");
	}
	public DemoB()
	{
		super("welcome to opps.............");
		System.out.println("demo A constructor Invoked");
	
	}

}
