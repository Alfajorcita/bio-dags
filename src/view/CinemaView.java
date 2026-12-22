package view;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CinemaView {

    private static final Scanner scanner = new Scanner(System.in);

    public static void meny() {
            System.out.println("✦ ✧ Välkommen till BioDags ✧ ✦");
            System.out.println("1. Visa filmer");
            System.out.println("2. Visa biografer");
            System.out.println("3. Visa alla filmvisningar");
            System.out.println("4. Boka filmvisning");
            System.out.println("5. Avsluta");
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


    public void showMessage(String message){
        System.out.println(message);
    }

}
