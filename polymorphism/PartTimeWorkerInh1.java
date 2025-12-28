class PartTimeWorkerInh1 extends Worker
{
	private double rate, totalHour;

	public PartTimeWorker(String i, String n, String d, String sd, double r, double th)
	{
		super(i,n,d,sd);	//calling to super() MUJST be the FIRST statement in subclass's constructor!
		rate = r;
		totalHour = th;
	}

	public double getRate() { return rate; }
	public double getTotalHour() { return totalHour; }

	public double calcPayment()
	{
		return (rate * totalHour + incentive);
	}

	public void calIncentive()
	{
		if(totalHour >  15)
		{
			incentive = 1000;
		}
		else incentive = 350;
	}

	public String toString()
	{
		return super.toString()+"\nRate per hour: RM"+rate+"\nTotal hours worked: "+totalHour+" hours(s)";
	}
}