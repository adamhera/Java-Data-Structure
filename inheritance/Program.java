//exercise inheritance
class Program
{
	private String name;
	private String manager;
	private int no_of_comm;
	private double cost;
	private int date;

	public void Program(String nm, String mg, int noc, double ct, int sd)
	{
		name = nm;
		manager = mg;
		no_of_comm = noc;
		cost = ct;
		date = sd;
	}

	public String getName(){return name;}
	public String getManager(){return manager;}
	public int getNoOfComm(){return no_of_comm;}
	public double getCost(){return cost;}
	public int getDate(){return date;}

	/*public double balance(double fee, int num)
	{

	}*/

	public String toString()
	{
		return "\nName: "+  name + "\nHead of program: "+ manager + "Number of members: "+ no_of_comm + "\nTotal budgeted cost:"+ cost +"\nDate: "+ date;
	}

}
