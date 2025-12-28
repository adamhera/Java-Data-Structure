import java.util.Scanner;
import java.io.IOException;

class WorkerAppPoly
{
	public static void clrscr() throws Exception
	{
		Scanner sc = new Scanner(System.in);

		System.out.print("\n\n\n\t\t\t<< Press ENTER to continue >> ");
		sc.nextLine();
		new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
	}

	/*public static void menu()
	{
		System.out.println("\t\t\tWELCOME TO RSWZ HR SYSTEM MANAGEMENT");
		System.out.println("\t\t\t~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		System.out.println("\n\t\t\t1. Store new full-time-worker data");
		System.out.println("\t\t\t2. Store new part-time-worker data");
		System.out.println("\t\t\t3. Display full-time-worker salary");
		System.out.println("\t\t\t4. Display part-time-worker salary");
		System.out.println("\t\t\t5. Exit");
		System.out.print("\n\t\t\tPlease input your choice >> ");
	}*/

	public static void main(String []args) throws Exception
	{
		Scanner sc = new Scanner(System.in);

		FullTimeWorker ftw[] = new FullTimeWorker[2];
		PartTimeWorker ptw[] = new PartTimeWorker[1];

		int bilptw = 0, bilftw = 0;

		for(;;)
		{
			//menu();
			int ch = Integer.parseInt(sc.nextLine());

			if(ch == 1)
			{
				if(bilftw == ftw.length)
				{
					System.out.println("\n\n\n\t\t\tSorry! The storage limit has already been reached. Please contact the app administrator.\n\n\n");
					clrscr();
				}
				else
				{
					System.out.println("\n\n\nFull-Time Worker Information");
					System.out.println("****************************\n");

					System.out.print("ID: ");
					String id = sc.nextLine();
					System.out.print("Name: ");
					String nm = sc.nextLine();
					System.out.print("Department: ");
					String dpmt = sc.nextLine();
					System.out.print("Start date [dd.mm.yyyy]: ");
					String sd = sc.nextLine();
					System.out.print("Basic Salary: RM");
					double bs = Double.parseDouble(sc.nextLine());
					System.out.print("Allowance: RM");
					double al = Double.parseDouble(sc.nextLine());
					System.out.print("Over-time: RM");
					double ot = Double.parseDouble(sc.nextLine());

					ftw[bilftw] = new FullTimeWorker(id, nm, dpmt, sd, bs, al, ot);

					bilftw++;

					clrscr();
				}
			}
			else if(ch == 2)
			{
				if(bilptw == ptw.length)
				{
					System.out.println("\n\n\n\t\t\tSorry! The storage limit has already been reached. Please contact the app administrator.\n\n\n");
					clrscr();
				}
				else
				{
					System.out.println("\n\n\nPart-Time Worker Information");
					System.out.println("****************************\n");

					System.out.print("ID: ");
					String id = sc.nextLine();
					System.out.print("Name: ");
					String nm = sc.nextLine();
					System.out.print("Department: ");
					String dpmt = sc.nextLine();
					System.out.print("Start date [dd.mm.yyyy]: ");
					String sd = sc.nextLine();
					System.out.print("Rate Per Hour: RM");
					double rph = Double.parseDouble(sc.nextLine());
					System.out.print("Total hours worked: ");
					int thw = Integer.parseInt(sc.nextLine());

					ptw[bilptw] = new PartTimeWorker(id, nm, dpmt, sd, rph, thw);

					bilptw++;
					clrscr();
				}
			}
			else if(ch == 3)	//Display certain full-time-worker salary using his id
			{
				clrscr();

				if(bilftw == 0)
				{
					System.out.print("\n\n\n\t\t\tSorry! No data. Please store data first.");
					clrscr();
				}
				else
				{
					System.out.print("\n\n\nPlease enter ID: ");
					String searchId = sc.nextLine();

					boolean found = false;

					for(int box=0; box<bilftw; box++)
					{
						if(ftw[box].getId().equals(searchId))
						{
							found = true;

							System.out.println("\n\n\nSalary information for below worker:");
							System.out.println(ftw[box].toString());

							//double totSal = ftw[box].calcSalary();

							//System.out.println("Total salary: RM"+totSal);

							clrscr();
							break;
						}
					}

					if(!found)	// equivalent to if(found == false)
					{
						System.out.println("\n\n\n\t\t\tSorry! The record is not found.\n\n\n");
						clrscr();
					}
				}
			}
			else if(ch == 4)	//Display part-time-worker salary
			{

			}
			else if(ch == 5)
			{
				System.out.println("\n\n\n\t\t\t!!! THANK YOU !!!");
				System.out.print("\n\n\nTerminating.... ");
				clrscr();
				break;
			}
			else
			{
				System.out.println("\n\n\n\t\t\tWrong input! Please re-enter your choice!\n\n\n");
				clrscr();
			}
		}
	}
}