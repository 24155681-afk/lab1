import java.util.Scanner;

public class program5{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first name: ");
        String firstName = sc.next();

        System.out.print("Enter Second Name: ");
        String lastName = sc.next();

        System.out.println(lastName + " " + firstName);

        sc.close();
    }
}

