import java.sql.Connection;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Choose choose = new Choose();
        choose.start();
    }
}
