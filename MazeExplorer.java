import java.util.Scanner;
public class MazeExplorer {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[][] maze = {
                {1, 1, 1, 1, 1},
                {1, 0, 0, 0, 1},
                {1, 0, 1, 0, 1},
                {1, 0, 0, 2, 1},
                {1, 1, 1, 1, 1}
        };
        int playerRow = 1;
        int playerCol = 1;
        int moves = 0;

        boolean gameOver = false;

        System.out.println("=== MAZE EXPLORER ===");
        System.out.println("Find the exit!");
        System.out.println("Commands: up, down, left, right");
        System.out.println("Type exit to quit.");
        while (!gameOver) {
            printMaze(maze, playerRow, playerCol);

            System.out.println("Moves: " + moves);

            System.out.print("Move: ");
            String command = input.next();

            if (command.equalsIgnoreCase("exit")) {

                System.out.println("You quit the game.");
                gameOver = true;
                continue;
            }

            int newRow = playerRow;
            int newCol = playerCol;

            if (command.equalsIgnoreCase("w")) {

                newRow--;

            } else if (command.equalsIgnoreCase("s")) {

                newRow++;

            } else if (command.equalsIgnoreCase("a")) {

                newCol--;

            } else if (command.equalsIgnoreCase("d")) {

                newCol++;

            } else {

                System.out.println("Invalid command!");
                continue;
            }

            if (newRow < 0 || newRow >= maze.length ||
                    newCol < 0 || newCol >= maze[0].length) {

                System.out.println("You cannot move outside the maze!");
                continue;
            }

            if (maze[newRow][newCol] == 1) {

                System.out.println("There is a wall!");
                continue;
            }

            playerRow = newRow;
            playerCol = newCol;

            moves++;

            System.out.println("Player moved successfully!");

            if (maze[playerRow][playerCol] == 2) {

                System.out.println("CONGRATULATIONS! YOU FOUND THE EXIT!");
                System.out.println("Successful moves: " + moves);

                gameOver = true;
            }
        }

        input.close();

        System.out.println("Game finished.");
    }

    public static void printMaze(int[][] maze, int playerRow, int playerCol) {

        System.out.println("\n=== MAZE ===");

        System.out.println("Legend: # wall, . path, E exit, P player");

        for (int i = 0; i < maze.length; i++) {

            for (int j = 0; j < maze[i].length; j++) {

                if (i == playerRow && j == playerCol) {

                    System.out.print("P ");

                } else if (maze[i][j] == 1) {

                    System.out.print("# ");

                } else if (maze[i][j] == 0) {

                    System.out.print(". ");

                } else if (maze[i][j] == 2) {

                    System.out.print("E ");
                }
            }

            System.out.println();
        }
    }
}
