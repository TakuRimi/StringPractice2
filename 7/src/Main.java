import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("write text");
        String word = scanner.nextLine();
        StringBuilder sb = new StringBuilder(word);
        int i = 0;
        while(i < sb.length()){
            if(sb.charAt(i) == ' ')
                sb.deleteCharAt(i);
            else{
                i++;
            }
        }
        System.out.println(sb);
    }
}