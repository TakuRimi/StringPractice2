public class Main {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello beautiful world");

        sb.delete(6,16);
        System.out.println(sb);
    }
}