import java.util.Scanner;

public class TakingInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter the ID:");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter the Name:");
        String name = sc.nextLine();
        System.out.print("Enter the Marks:");
        float marks = sc.nextFloat();
        System.out.println("ID:" + id + " Name:" + name + " Marks:" + marks);
    }
}
