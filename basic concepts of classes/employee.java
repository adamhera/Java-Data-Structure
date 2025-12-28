//PRACTICE METHODS

public class employee{
	private String name;
	private String address;
	private String sex;
	private String position;
	private double wage;

	//Default constructor
	public employee()
	{
		wage = 0.0;
	}

	//normal constructor
	public employee(String nm, String ad, String sx, String pst, double wg)
	{
		name = nm;
		address = ad;
		sex = sx;
		position = pst;
		wage = wg;
	}

	//mutator = set method
	public void setData(String nm, String ad, String sx, String pst, double wg)
	{
			name = nm;
			address = ad;
			sex = sx;
			position = pst;
			wage = wg;
	}

	//accessor = get method
	public String getName(){return name;}
	public String getAddress(){return address;}
	public String getSex(){return sex;}
	public String getPosition(){return position;}
	public double getWage(){return wage;}

	//processor
	public double taxCalculation()
	{
		double tax;
		tax = wage - 1.8 / 100;
		return tax;
	}

	//printer
	public String toString()
	{
		return("Name: " + name + "\nAddress: " + address + "\nSex: " + sex + "\nPosition: " + position + "\nWage: " + wage + "\nTax: " + taxCalculation());
    }


}