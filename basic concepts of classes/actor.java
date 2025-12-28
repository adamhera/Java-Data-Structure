// JAVA APP = Example

public class actor{
	private String actName;
	private String movieName;
	private double hourWork;

	//default constructor
	public actor()
	{
		actName = "";
		movieName = "";
		hourWork = 0.0;
	}

	//mutator
	public void setData(String n, String m, double h)
	{
		actName = n;
		movieName = m;
		hourWork = h;
	}

	//processor
	public double ActorPayment()
	{
		return(hourWork * 350);
	}

	public double Payment1000()
	{
		double pay1 = 0.0;

		if(ActorPayment() > 1000)
		{
			System.out.println(toString());
		}
	double payment=ActorPayment()+pay1;
        return payment;
	}

	//to display
	public String toString()
	{
		return(actName +" " + movieName +" " +hourWork + " " + ActorPayment());
	}
}