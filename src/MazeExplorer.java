import java.util.Scanner;

public class MazeExplorer {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] maze = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 1, 0, 1},
                {1, 1, 1, 0, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 0, 2, 1},
                {1, 1, 1, 1, 1, 1, 1}
        };

        int row = 1;
        int col = 1;
        int moves = 0;
        boolean playing = true;
        boolean win = false;

        System.out.println("MAZE EXPLORER");
        System.out.println("Legend: # wall, . path, E exit, P player");
        System.out.println("Commands: up, down, left, right, exit");

        while (playing) {
            System.out.println();
            printMaze(maze, row, col);
            System.out.print("Move: ");
            String command = sc.nextLine().trim().toLowerCase();

            int newRow = row;
            int newCol = col;
            boolean valid = true;

            if (command.equals("up")) {
                newRow = row - 1;
            } else if (command.equals("down")) {
                newRow = row + 1;
            } else if (command.equals("left")) {
                newCol = col - 1;
            } else if (command.equals("right")) {
                newCol = col + 1;
            } else if (command.equals("exit")) {
                playing = false;
                valid = false;
            } else {
                System.out.println("Wrong command, use up, down, left, right or exit");
                valid = false;
            }

            if (valid == true) {
                if (newRow < 0 || newRow >= maze.length || newCol < 0 || newCol >= maze[0].length) {
                    System.out.println("You cannot go outside the maze");
                } else if (maze[newRow][newCol] == 1) {
                    System.out.println("This is a wall, you cannot go there");
                } else {
                    row = newRow;
                    col = newCol;
                    moves++;
                    System.out.println("Player moves one cell " + command);
                    if (maze[row][col] == 2) {
                        win = true;
                        playing = false;
                    }
                }
            }
        }

        System.out.println();
        if (win == true) {
            printMaze(maze, row, col);
            System.out.println("You reached the exit!");
        } else {
            System.out.println("You quit the game");
        }
        System.out.println("Successful moves: " + moves);
    }

    static void printMaze(int[][] maze, int row, int col) {
        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[i].length; j++) {
                if (i == row && j == col) {
                    System.out.print("P ");
                } else if (maze[i][j] == 1) {
                    System.out.print("# ");
                } else if (maze[i][j] == 2) {
                    System.out.print("E ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }
}