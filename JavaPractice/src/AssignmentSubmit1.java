import java.util.ArrayList;
import java.util.Scanner;
public class AssignmentSubmit1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> evenNumbers = new ArrayList<>();
        ArrayList<Integer> oddNumbers = new ArrayList<>();
        System.out.println("Enter 10 integers:");
        for (int i = 0; i < 10; i++) {
            int tenNumbers = scanner.nextInt();
            if (tenNumbers % 2 == 0) {
                 evenNumbers.add(tenNumbers);
            } else {
                  oddNumbers.add(tenNumbers);
                  }
            }
        System.out.println("Even numbers:" + " " + evenNumbers);
        System.out.println("Odd numbers:" + " " + oddNumbers);
    }
}
