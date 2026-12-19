import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter word: ");

        String word = scanner.nextLine();
        System.out.println(word);

        StringBuilder sb = new StringBuilder(word);
        sb.reverse();
        System.out.print("Reversed: ");
        System.out.println(sb);

    }
}