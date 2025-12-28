import java.util.Scanner;
import java.io.IOException;

class BookingApp
{
	public static void clrscr() throws Exception
		{
			Scanner sc = new Scanner(System.in);
			System.out.print("\n\n\n\t\t\tPress ENTER to continue");
			sc.nextLine();
			new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
	    }

	    /*public static void BookingMenu()
	    {
			System.out.println("\t\t\tWELCOME TO BOOKING APP SYSTEM ");
			System.out.println("\t\t\t~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
			System.out.println("\n\t\t\t1. Store new bookig data for larger room");
			System.out.println("\t\t\t2. Display the whole information of the larger rooms booking authorized by Head of DCS Program.");
			System.out.println("\t\t\t3. Display the whole information of the larger rooms booked at anytime");
			System.out.println("\t\t\t4. Exit");
		    System.out.print("\n\t\t\tPlease input your choice >> ");
		}*/

		public static void main(String[]args) throws Exception
		{
			Scanner vc = new Scanner(System.in);
			/*System.out.println("Enter how many customers: ");
			int size = vc.nextInt();*/
			LargerRoom LR[] = new  LargerRoom[2];

			int bilLR = 0;

			System.out.println("\t\t\tWELCOME TO BOOKING APP SYSTEM ");
			System.out.println("\t\t\t~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

			for(;;)
			{
				BookingMenu();
				int ba = Integer.parseInt(vc.nextLine());

				if(ba==1)
				{
					System.out.print("Enter name: ");
					String n = vc.nextLine();
					System.out.print("Enter room number:");
					String r = vc.nextLine();
					System.out.print("Enter booking hour in 24 hours system: ");
					int h = vc.nextInt();
					System.out.print("Enter booking minute in 24 hours system: ");
					int m = vc.nextInt();
					System.out.print("Authorized person: ");
					String a = vc.nextLine();

					LR[bilLR] = new LargerRoom(n, r, h, m, a);

					bilLR++;
					clrscr();
				}
				else if(ba == 2) //Display the whole information of the larger rooms booking authorized by Head of DCS Program.
				{
					clrscr();

					if(bilLR == 0)
					{
						System.out.print("\n\n\n\t\t\tSorry! No data. Please store data first.");
					    clrscr();
					}
					else
					{
						System.out.print("Enter authorized person: ");
						String searchAP = vc.nextLine();

						boolean found = false;

						for(int box=0; box<bilLR; box++)
						{
							if(LR[box].getTheauthorizedperson().equals(searchAP))
							{
								found = true;

								System.out.println("\n\n\nInformation of the larger rooms booked by "+ " "+ searchAP);
								System.out.println(LR[box].toString());

								clrscr();
							    break;
							}
						}
						if(!found)
						{
							System.out.println("\n\n\n\t\t\tSorry! The record is not found.\n\n\n");
						    clrscr();
						}
					}

				}
				else if(ba==3) //Display the whole information of the larger rooms booked at anytime1
				{

				}
			}
		}
}

System.out.println("Booking time hh mm ");

System.out.println("Booking date dd mm yy: ");
String date [] = vc.nextLine().split();

int day = Integer.parseInt(date[0]);
int mth = Integer.parseInt(date[1]);
int year = Integer.parseInt(date[2]);