class CardApp
{
	public static void main(String[] args)
	{
		Card n[] = new Card[2];
		n[0] = new Birthday ("Adam","28/04/2003");
		n[1] = new HariRaya ("Afrina");
		n[0].greeting();
		n[1].greeting();

	}

}