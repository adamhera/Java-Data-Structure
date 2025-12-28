class HariRaya extends Card
{
	public HariRaya(String r)
	{
		super(r);
	}

	public void greeting()
	{
		System.out.println("Dear" + super.recipient + ", Selamat Hari raya");
	}
}