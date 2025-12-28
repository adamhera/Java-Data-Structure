public abstract class Card
{
	protected String recipient;

	public Card(String r)
	{
		recipient = r;
	}

	public abstract void greeting();

}