class Client
{
	//attributes
	private String name, address, phone, danceClass;

	//methods
	//THREE common method types:- (1) storer(input), (2) getter/processor(process), (3) printer(output)

	//storer:- (1) default constructor + ordinary storer method, (2) normal constructor

	//(1)default constructor + ordinary storer method
	public Client()
	{ }

	public void store(String n, String a, String p, String d)
	{
		name =  n;
		address = a;
		phone = p;
		danceClass = d;
	}

	//(2) normal constructor - must have at least One parameter
	public Client(String n, String a, String p, String d)
	{
		name =  n;
		address = a;
		phone = p;
		danceClass = d;
	}

	//GETTER@PROCESSOR- (1) getter, (2) processor

	//getter- to return out data of attribute, means one getter method for one attribute
	public String getName() { return name; }
	public String getAddress() { return address; }
	public String getPhone() { return phone; }
	public String getDanceClass() { return danceClass; }

	//(2)processor

	//PRINTER- (1)void, (2)String

	//(1)void
	public void papar()
	{
		System.out.println("nName: " + name);
		System.out.println("Address: " + address);
		System.out.println("Phone number: " + phone);
		System.out.println("Class name: " + danceClass);
	}

	//(2) String - toSTring
	public String toString()
	{
		String info = "\nName: " + name + "\nAddress: " + address "\nPhone number: " + "nClass name: " + danceClass;

		return info;
	}

}