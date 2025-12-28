import java.util.*;

public class ActorApp
{
	public static void main(String[]args)
	{
		Scanner a = new Scanner(System.in);

		//create an object
		actor e = new actor();

		System.out.println("Enter actor's name:");
		String n = a.nextLine();
		System.out.println("Enter actor's movie:");
		String m = a.nextLine();
		System.out.println("Enter hour work:");
		double h = a.nextDouble();

		//to set the objects values
		e.setData(n, m, h);

		//To display
		System.out.println(e.toString());
	}
}

