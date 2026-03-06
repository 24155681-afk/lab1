import java.util.Scanner;

public class program3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter day no (1-31): ");
        int day = sc.nextInt();

        String weekDay;
        switch (day % 7) {
            case 1:
                weekDay = "Sunday";
                break;
            case 2:
                weekDay = "Monday";
                break;
            case 3:
                weekDay = "Tuesday";
                break;
            case 4:
                weekDay = "Wednesday";
                break;
            case 0:
                weekDay = "Thursday";
                break;
            case 6:
                weekDay = "Friday";
                break;
            case 5:
                weekDay = "Saturday";
                break;
            default:
                weekDay = "Invalid day";
        }

        System.out.println("Display the week day: " + weekDay);

        sc.close();
    }
}
