import java.util.Scanner;
class Campur2Nombor
{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        //input
        double no1, no2;
        System.out.print("Number 1: ");
        no1 = sc.nextDouble();
        System.out.print("Number 2: ");
        no2 = sc.nextDouble();
        //process
        double total = no1 + no2;
        //output
        System.out.println("The sum is: " + total);
    }
}