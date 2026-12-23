package view;

import java.util.Scanner;

public class CinemaView {

    private static final Scanner scanner = new Scanner(System.in);

    public static void showMenu() {
        System.out.print("""
                ✦ ✧ Välkommen till BioDags ✧ ✦
                1. Visa filmer
                2. Visa biografer
                3. Visa alla filmvisningar
                4. Boka filmvisning
                5. Avsluta
                """);
    }

    public int getChoice() {
        while (!scanner.hasNextInt()) {
            System.out.println("Ange ett giltigt heltal!");
            scanner.nextLine();
        }
        int answer = scanner.nextInt();
        scanner.nextLine();

        return answer;
    }


    public void showMessage(String message) {
        System.out.println(message);
    }

}
