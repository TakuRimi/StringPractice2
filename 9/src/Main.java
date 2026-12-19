import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        StringBuilder sb = new StringBuilder("Hello");
        int choice = 0;
        while(choice != 6){
            System.out.println("===== TEXT EDITOR =====\n" +
                    "1. Append text\n" +
                    "2. Insert text\n" +
                    "3. Delete character\n" +
                    "4. Reverse text\n" +
                    "5. Show text\n" +
                    "6. Exit\n");
            System.out.println("Enter your choice");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice){
                case 1:
                    System.out.println("Enter text to append: ");
                    String text = scanner.nextLine();
                    sb.append(text);
                    break;
                case 2:
                    System.out.println("Enter index to insert: ");
                    int index = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter text to insert: ");
                    String text2 = scanner.nextLine();
                    if(index >= 0 && index <= sb.length()) {
                        sb.insert(index, text2);
                    }
                    else{
                        System.out.println("Invalid index");
                    }
                    break;
                case 3:
                    System.out.println("enter index to delete");
                    int index3 = scanner.nextInt();
                    if(index3 >= 0 && index3 < sb.length()){
                        sb.deleteCharAt(index3);
                    }
                    else{
                        System.out.println("Invalid index");
                    }
                    scanner.nextLine();
                    break;
                case 4:
                    sb.reverse();
                    break;
                case 5:
                    System.out.println(sb);
                    break;
                case 6:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }

    }
}