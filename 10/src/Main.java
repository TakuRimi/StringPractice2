import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] names = new String[3];
        int[] ages = new int[3];
        int[] grades = new int[3];
        StringBuilder sb = new StringBuilder();
        double sum = 0;
        for(int i = 0; i < 3 ; i++){
            System.out.println("Write name");
            names[i] = scanner.nextLine();
            System.out.println("Write age");
            ages[i] = scanner.nextInt();
            System.out.println("Write grade");
            grades[i] = scanner.nextInt();

            while(grades[i] < 0 || grades[i] > 100) {
                System.out.println("Invalid grade. Enter a grade from 0 to 100:");
                grades[i] = scanner.nextInt();

            }
            sum += grades[i];

            scanner.nextLine();

        }
        double average = sum / 3.0;
        sb.append("===== STUDENT REPORT =====\n");

        for(int j = 0; j < 3; j++){
        sb.append(j + 1).append(". ");
        sb.append(names[j] + " | ");
        sb.append("Age: "+ages[j]+ " | ");
        sb.append("Grade: "+ grades[j]);
        sb.append("\n");
        }
        sb.append("\nAverage grade: ").append(average);
        System.out.println(sb.toString());



    }
}