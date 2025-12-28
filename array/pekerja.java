//TOPIC - array of an object

public class pekerja{

	private String name;
	private int age;
	private String gender;
	private double salary;

	//default constructor
	public pekerja()
	{
		name = "";  //empty string
		age = 0;
		gender = "";  //empty string
		salary = 0.0;
	}

	//mutator
	public void setPekerja(String n, int a, String g, double s)
	{
		name = n;
		age = a;
		gender = g;
		salary = s;
	}

	//accessor
	public String getName(){return name;}
	public int getAge(){return age;}
	public String getGender(){return gender;}
	public double getSalary(){return salary;}

	//to display
	public String toString()
	{
		return("*** Employee's Personal Data ***" +  "\nName : " + name + "\nAge : " + age + "\nGender : " + gender + "\nSalary : " + salary);
	}
}