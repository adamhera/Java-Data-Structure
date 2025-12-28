//TOPIC = Methods - constructor

public class account{

private String name;
private int Id;
private double balance;

//Default constructor
public account ()
{
	name = null;
	Id = 0;
	balance = 0.0;
}

//Normal constructor
/* receives several values from the main method through parameters / initiazile the data members*/
public account(String n, int i, double b)
{
	name = n;
	Id = i;
	balance = b;

}

//Copy constructor
// intializes a new object by using the values of an existing object
public account(account oldAcc)
{
	name = oldAcc.name;
	Id = oldAcc.Id;
	balance = oldAcc.balance;
}

//mutator = set method
//to change one or more of an object's values, doesnot return any value
//void method
//has arguments(paraameter list) to set variables

public void setAccount(String n, int i, double b)
{
	name = n;
	Id = i;
	balance = b;
}

//accessor = get method
//to retrieve the values stored in objects variables
//returns a value
//no arguments(parameter list)
public String getOwnerName(){return name;}
public int getId(){return Id;}
public double getBalance(){return balance;}

//printer
//toString() - is a method that returns a string representation of an object attributes
public String toString()
{
	return ("Name : " + name + "ID : " + Id + "\nBalance : " + balance);
}

//display() - is a method that display a string representation of an object attributes
public void display()
{
	System.out.println("Name : " + name + "ID : " + Id + "\nBalance : " + balance);
}

//processor - method used for calculation purpose
public double calculationNewBalance(double withdrawal)
{
	double newBalance;
	newBalance = balance - withdrawal;
	return newBalance;
}

}


