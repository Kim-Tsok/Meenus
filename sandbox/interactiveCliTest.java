import java.util.Scanner;

public class interactiveCliTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();
            if ("exit".equalsIgnoreCase(input)) break;
            System.out.println("Executed: " + input);
        }
    }
}
