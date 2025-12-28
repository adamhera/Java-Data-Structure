import java.util.Scanner;

class accountApp
{
	public static void main(String []args)
	{
		Scanner sc = new Scanner(System.in);

		//input
		System.out.println("Enter your name: ");
		String n = sc.nextLine();
		System.out.println("Enter your ID: ");
		int i = sc.nextInt();
		System.out.println("Enter your balance: ");
		double b = sc.nextDouble();

		//create an object
		account aziz = new account();
		aziz.setAccount(n, i ,b);


	}
}

