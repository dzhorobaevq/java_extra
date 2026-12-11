import java.util.Scanner;
import java.util.Random;
public class BattleShip {

    static final int SIZE = 10;
    static final int SHIPS = 3;

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        char[][] playerBoard = new char[SIZE][SIZE];
        char[][] computerBoard = new char[SIZE][SIZE];

        initializeBoard(playerBoard);
        initializeBoard(computerBoard);

        System.out.println("=== BATTLESHIP GAME ===");

        System.out.println("\nPlace your 3 ships:");
        placePlayerShips(playerBoard, input);

        System.out.println("\nComputer is placing ships...");
        placeComputerShips(computerBoard);

        System.out.println("Computer ships are ready!");

        int playerShips = SHIPS;
        int computerShips = SHIPS;

        int playerShots = 0;
        int computerShots = 0;

        while (playerShips > 0 && computerShips > 0) {

            printBoards(playerBoard, computerBoard);

            System.out.println("\n=== YOUR TURN ===");

            boolean hit = playerTurn(computerBoard, input);

            playerShots++;

            if (hit) {
                computerShips--;
                System.out.println("HIT! Computer ships remaining: " + computerShips);
            } else {
                System.out.println("MISS!");
            }

            if (computerShips == 0) {
                break;
            }

            // Computer turn
            System.out.println("\n=== COMPUTER TURN ===");

            boolean computerHit = computerTurn(playerBoard);

            computerShots++;

            if (computerHit) {
                playerShips--;
                System.out.println("Computer HIT your ship!");
                System.out.println("Your ships remaining: " + playerShips);
            } else {
                System.out.println("Computer MISS!");
            }
        }

        printBoards(playerBoard, computerBoard);

        System.out.println("\n========== GAME OVER ==========");

        if (computerShips == 0) {
            System.out.println("CONGRATULATIONS! YOU WON!");
        } else {
            System.out.println("COMPUTER WON!");
        }

        System.out.println("Player valid shots: " + playerShots);
        System.out.println("Computer valid shots: " + computerShots);
        System.out.println("Total valid shots: " + (playerShots + computerShots));

        input.close();
    }

    public static void initializeBoard(char[][] board) {

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = '~';
            }
        }
    }

    public static void printBoards(char[][] playerBoard, char[][] computerBoard) {

        System.out.println("\nYOUR BOARD\t\tCOMPUTER BOARD");

        System.out.print("  ");

        for (int j = 0; j < SIZE; j++) {
            System.out.print(j + " ");
        }

        System.out.print("\t  ");

        for (int j = 0; j < SIZE; j++) {
            System.out.print(j + " ");
        }

        System.out.println();

        for (int i = 0; i < SIZE; i++) {

            System.out.print(i + " ");

            for (int j = 0; j < SIZE; j++) {
                System.out.print(playerBoard[i][j] + " ");
            }

            System.out.print("\t" + i + " ");

            for (int j = 0; j < SIZE; j++) {

                if (computerBoard[i][j] == 'S') {
                    System.out.print("~ ");
                } else {
                    System.out.print(computerBoard[i][j] + " ");
                }
            }

            System.out.println();
        }
    }

    public static void placePlayerShips(char[][] board, Scanner input) {

        int placed = 0;

        while (placed < SHIPS) {

            System.out.println("\nPlace ship " + (placed + 1));

            System.out.print("Enter row (0-9): ");
            int row = input.nextInt();

            System.out.print("Enter column (0-9): ");
            int col = input.nextInt();

            if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) {
                System.out.println("Invalid coordinates! Try again.");
            }

            else if (board[row][col] != '~') {
                System.out.println("This cell is already occupied!");
            }

            else {
                board[row][col] = 'S';
                placed++;

                System.out.println("Ship placed successfully!");
            }
        }
    }

    public static void placeComputerShips(char[][] board) {

        Random random = new Random();

        int placed = 0;

        while (placed < SHIPS) {

            int row = random.nextInt(SIZE);
            int col = random.nextInt(SIZE);

            if (board[row][col] == '~') {

                board[row][col] = 'S';
                placed++;
            }
        }
    }

    public static boolean playerTurn(char[][] board, Scanner input) {

        while (true) {

            System.out.print("\nYour shot - enter row (0-9): ");
            int row = input.nextInt();

            System.out.print("Enter column (0-9): ");
            int col = input.nextInt();

            if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) {

                System.out.println("Invalid coordinates! Try again.");
            }

            else if (board[row][col] == 'X' || board[row][col] == 'o') {

                System.out.println("You already shot here! Try again.");
            }

            else {

                if (board[row][col] == 'S') {

                    board[row][col] = 'X';
                    return true;

                } else {

                    board[row][col] = 'o';
                    return false;
                }
            }
        }
    }

    public static boolean computerTurn(char[][] board) {

        Random random = new Random();

        while (true) {

            int row = random.nextInt(SIZE);
            int col = random.nextInt(SIZE);

            if (board[row][col] == 'X' || board[row][col] == 'o') {
                continue;
            }

            System.out.println("Computer shot: row " + row + ", column " + col);

            if (board[row][col] == 'S') {

                board[row][col] = 'X';
                return true;

            } else {

                board[row][col] = 'o';
                return false;
            }
        }
    }
}
