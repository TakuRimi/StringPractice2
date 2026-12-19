import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("write text");
        String word = scanner.nextLine();
        StringBuilder sb = new StringBuilder(word);

        for(int i = 0; i < sb.length(); i++){
            if(Character.isDigit(sb.charAt(i))){
                sb.setCharAt(i, '*');
            }
        }
        System.out.println(sb);
    }
}