import java.util.Scanner;

public class IT26102569Lab8Q4 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] studentsArray = new int[8];

        
        for (int i = 0; i < 8; i++) {

            System.out.print("Enter Student ID (" + (i + 1) + "/8): ");
            int id = input.nextInt();

            if (id <= 0) {
                System.out.println("Error: Please Enter ONLY Positive Numbers");
                i--;
            } else {
                studentsArray[i] = id;
            }
        }

        
        System.out.println("\nStudent IDs:");

        for (int i = 0; i < 8; i++) {
            System.out.print(studentsArray[i] + " ");
        }

        
        System.out.print("\n\nEnter Student ID to Search: ");
        int searchID = input.nextInt();

        boolean found = false;

        for (int i = 0; i < 8; i++) {
            if (studentsArray[i] == searchID) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Student is Available");
        } else {
            System.out.println("Student is Not Available");
        }

        input.close();
    }
}
