class Birthday extends Card
{
	private String date;

	public Birthday(String r, String d)
	{
		super(r);
		date = d;
	}

	public void greeting()
	{
		System.out.println("Dear " + super.recipient + "\nHappy Birthday " + date);
	}

}