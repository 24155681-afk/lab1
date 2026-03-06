import java.util.Scanner;

public class program1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Roll No: ");
        String rollNo = sc.nextLine();
        System.out.print("Enter Section: ");
        String section = sc.nextLine();
        System.out.print("Enter Branch: ");
        String branch = sc.nextLine();

        System.out.println("Display Name\n" + name);
        System.out.println("Display Roll No\n" + rollNo);
        System.out.println("Display Section\n" + section);
        System.out.println("Display Branch\n" + branch);

        sc.close();
    }
}
