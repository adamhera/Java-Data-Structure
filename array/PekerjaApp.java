//TOPIC - array of an object
import java.util.Scanner;

public class PekerjaApp{
	public static void main(String[]args){

		Scanner cs = new Scanner(System.in);
		double sum = 0.0;
		double avg;
		pekerja[] emp = new pekerja[3];

		for(int i = 0; i<3; i++)
		{

			//input
			System.out.print("Enter your name: ");
			String n = cs.nextLine();
			System.out.print("Enter your age: ");
			int a = Integer.parseInt(cs.nextLine());
			System.out.print("Enter your gender: ");
			String g = cs.nextLine();
			System.out.print("Enter your salary: ");
			double s = Double.parseDouble(cs.nextLine());

			//to create an object of the array
			emp[i] = new pekerja();
			//mutator - to store data
			emp[i].setPekerja(n, a, g, s);

			System.out.println(emp[i]);
			sum += emp[i].getSalary();
		}

		avg = sum/3;
		System.out.println("The average is " + avg);
	}
}