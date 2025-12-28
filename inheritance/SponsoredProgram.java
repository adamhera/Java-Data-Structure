//exercise inheritance
class SponsoredProgram extends Program
{
	private String sponsoringCompany;
	private int sponsoringAmount;

	public void SponsoredProgram(String nm, String mg, int noc, double ct, int sd, String sc, int sa)
	{
		super(nm, mg, noc, ct, sd);
		sponsoringCompany = sc;
		sponsoringAmount = sa;
	}

	public String getsponsoringCompany(){return sponsoringCompany;}
	public int getsponsoringAmount(){return sponsoringAmount;}
}