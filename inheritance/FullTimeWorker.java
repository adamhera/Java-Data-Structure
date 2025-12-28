class FullTimeWorker extends Worker
{
	private double basic, allow, ot;

	public FullTimeWorker(String i, String n, String d, String sd, double b, double a, double o)
	{
		super(i,n,d,sd);	//calling to super() MUJST be the FIRST statement in subclass's constructor!
		basic = b;
		allow = a;
		ot = o;
	}

	public double getBasic() { return basic; }
	public double getAllow() { return allow; }
	public double getOt() { return ot; }

	public double calcPayment()
	{
		//if basic < 5000, incentive * 5, else incentive * 2

		if(basic < 5000)
			incentive = incentive * 5;
		else
			incentive = incentive * 2;

		return incentive + basic + allow + ot;
	}

	//kalau guna private, boleh gina setter method = setIncentive(500);
	public void calIncentive()
	{
		if(basic > 5000)
		{
			incentive = 2000;
		}
		else
		incentive = 500;
	}

	public String toString()	//overridden method:- a method with exactly the same signature (name & parameters) between superclass's and subclass's methods.
	{
		return super.toString()+"\nBasic Salary: RM"+basic+"\nAllowance: RM"+allow+"\nOver Time: RM"+ot;
	}
}