import java.util.Scanner;

class Campur2Nombor2
{
    public static void x(double total)
    {
        System.out.println("The sum is: "+ total);
    }
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        //input
        int no1, no2;
        System.out.print("Number 1: ");
        no1 = sc.nextInt();
        System.out.print("Number 2: ");
        no2 = sc.nextInt();
        //process
        double total = no1 + no2;
        //output
        x(total);
    }
}