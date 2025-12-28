abstract class Worker	//genenral @ parent @ super class
{
	private String id, name, dpmt, startDate;
	protected double incentive;	// for all workers

	/*
		If NO default constructor ever defined in superclass, but there is only normal constructor, ALL subclasses MUST define
		normal constructor as well.
	*/
	public Worker(String i, String n, String d, String sd)
	{
		id = i;
		name = n;
		dpmt = d;
		startDate = sd;
	}

	//setter method
	public void setIncentive(double inc)
	{
		incentive = inc;
	}

	public abstract double calcPayment();
	public abstract void calIncentive();

	public String getId() { return id; }
	public String getName() { return name; }
	public String getDpmt() { return dpmt; }
	public String getStartDate() { return startDate; }
	public double getIncentive() { return incentive; }

	public String toString()
	{
		return "\nID: "+id+"\nName: "+name+"\nDepartment: "+dpmt+"\nStart Date: "+startDate;
	}
}