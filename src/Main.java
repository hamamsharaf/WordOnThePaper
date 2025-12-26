import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();
        scanner.nextLine();

        while (t-- > 0) {
            char[][] grid = new char[8][8];

            for (int i = 0; i < 8; i++) {
                String line = scanner.nextLine();
                grid[i] = line.toCharArray();
            }

            StringBuilder word = new StringBuilder();

            for (int col = 0; col < 8; col++) {
                for (int row = 0; row < 8; row++) {
                    char c = grid[row][col];
                    if (c != '.') {
                        word.append(c);
                    }
                }
            }

            System.out.println(word.toString());
        }

        scanner.close();
    }
}