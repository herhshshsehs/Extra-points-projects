import java.util.Scanner;
import java.util.Random;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Random rand = new Random();

        char[][] player = new char[10][10];
        char[][] computer = new char[10][10];

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                player[i][j] = '~';
                computer[i][j] = '~';
            }
        }

        System.out.println("BATTLESHIP");
        System.out.println("~ water, S ship, X hit, o miss");
        System.out.println("Rows and columns are from 0 to 9");
        System.out.println();

        int count = 0;
        while (count < 3) {
            System.out.println("Place ship number " + (count + 1));
            System.out.print("Row: ");
            int r = readInt();
            System.out.print("Column: ");
            int c = readInt();

            if (r < 0 || r > 9 || c < 0 || c > 9) {
                System.out.println("Wrong coordinates, use numbers 0-9");
            } else if (player[r][c] == 'S') {
                System.out.println("There is already a ship here");
            } else {
                player[r][c] = 'S';
                count++;
                System.out.println("Ship placed");
            }
        }

        count = 0;
        while (count < 3) {
            int r = rand.nextInt(10);
            int c = rand.nextInt(10);
            if (computer[r][c] != 'S') {
                computer[r][c] = 'S';
                count++;
            }
        }

        int playerShips = 3;
        int computerShips = 3;
        int playerShots = 0;
        int computerShots = 0;

        while (playerShips > 0 && computerShips > 0) {
            printBoards(player, computer, false);

            boolean ok = false;
            int r = 0;
            int c = 0;
            while (ok == false) {
                System.out.print("Your shot, row: ");
                r = readInt();
                System.out.print("Your shot, column: ");
                c = readInt();

                if (r < 0 || r > 9 || c < 0 || c > 9) {
                    System.out.println("Wrong coordinates, use numbers 0-9");
                } else if (computer[r][c] == 'X' || computer[r][c] == 'o') {
                    System.out.println("You already shot here, try another cell");
                } else {
                    ok = true;
                }
            }

            playerShots++;
            System.out.println("Your shot: row " + r + ", column " + c);
            if (computer[r][c] == 'S') {
                computer[r][c] = 'X';
                computerShips--;
                System.out.println("Hit!");
            } else {
                computer[r][c] = 'o';
                System.out.println("Miss.");
            }

            if (computerShips > 0) {
                int cr = rand.nextInt(10);
                int cc = rand.nextInt(10);
                while (player[cr][cc] == 'X' || player[cr][cc] == 'o') {
                    cr = rand.nextInt(10);
                    cc = rand.nextInt(10);
                }

                computerShots++;
                System.out.println("Computer shot: row " + cr + ", column " + cc);
                if (player[cr][cc] == 'S') {
                    player[cr][cc] = 'X';
                    playerShips--;
                    System.out.println("Hit!");
                } else {
                    player[cr][cc] = 'o';
                    System.out.println("Miss.");
                }
            }
        }

        System.out.println();
        System.out.println("GAME OVER");
        printBoards(player, computer, true);
        if (computerShips == 0) {
            System.out.println("You win!");
        } else {
            System.out.println("Computer wins!");
        }
        System.out.println("Your shots: " + playerShots);
        System.out.println("Computer shots: " + computerShots);
    }

    static int readInt() {
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print("That is not a number, try again: ");
        }
        return sc.nextInt();
    }

    static void printBoards(char[][] player, char[][] computer, boolean showShips) {
        System.out.println();
        System.out.println("   YOUR BOARD            COMPUTER BOARD");
        System.out.println("   0 1 2 3 4 5 6 7 8 9      0 1 2 3 4 5 6 7 8 9");
        for (int i = 0; i < 10; i++) {
            System.out.print(i + "  ");
            for (int j = 0; j < 10; j++) {
                System.out.print(player[i][j] + " ");
            }
            System.out.print("   " + i + "  ");
            for (int j = 0; j < 10; j++) {
                if (computer[i][j] == 'S' && showShips == false) {
                    System.out.print("~ ");
                } else {
                    System.out.print(computer[i][j] + " ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }
}