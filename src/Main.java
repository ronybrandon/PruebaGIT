import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextInt()) {
            int jidenVotes = scanner.nextInt();
            int drumpVotes = scanner.nextInt();

            if (jidenVotes > drumpVotes) {
                System.out.println("Jiden");
            } else if (drumpVotes > jidenVotes) {
                System.out.println("Drump");
            } else {
                System.out.println("No");
            }
            scanner.close();
        }
    }
}