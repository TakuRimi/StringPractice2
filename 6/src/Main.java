import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter n");
        int n = scanner.nextInt();
        StringBuilder sb = new StringBuilder();
        if(n < 1){
            System.out.println("Invalid number");
        }
        else{
            for(int i = 1; i < n+1;i++){
                if(i < n){
                    sb.append(i);
                    sb.append(", ");
                }
                else if(i == n){
                    sb.append(i);
                }
            }
            System.out.println(sb);
        }
    }
}