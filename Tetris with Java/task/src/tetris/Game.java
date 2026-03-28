package tetris;

import java.util.Scanner;

public class Game {

    private Integer[][] O = {{4, 14, 15, 5}};
    private Integer[][] I = {{4, 14, 24, 34}, {3, 4, 5, 6}};
    private Integer[][] S = {{5, 4, 14, 13}, {4, 14, 15, 25}};
    private Integer[][] Z = {{4, 5, 15, 16}, {5, 15, 14, 24}};
    private Integer[][] L = {{4, 14, 24, 25}, {5, 15, 14, 13}, {4, 5, 15, 25}, {6, 5, 4, 14}};
    private Integer[][] J = {{5, 15, 25, 24}, {15, 5, 4, 3}, {5, 4, 14, 24}, {4, 14, 15, 16}};
    private Integer[][] T = {{4, 14, 24, 15}, {4, 13, 14, 15}, {5, 15, 25, 14}, {4, 5, 6, 15}};

    private Scanner sc = new Scanner(System.in);

    public void startGame() {

        String blockType = sc.nextLine();
        String[] dims = sc.nextLine().split(" ");

        int width = Integer.parseInt(dims[0]);
        int height = Integer.parseInt(dims[1]);

        Grid grid = new Grid();
        grid.initializeGrid(width, height);
        grid.printGrid();
        System.out.println();
        grid.setPiece(getBlock(blockType));

        while (true) {
            String command = sc.nextLine();

            switch (command) {
                case "left":
                    grid.left();
                    break;
                case "right":
                    grid.right();
                    break;
                case "down":
                    grid.down();
                    continue;
                case "rotate":
                    grid.rotate();
                    break;
                case "exit":
                    return;
            }
            grid.down();   // auto fall
        }
    }

    private Integer[][] getBlock(String block) {
        return switch (block) {
            case "T" -> T;
            case "J" -> J;
            case "L" -> L;
            case "S" -> S;
            case "Z" -> Z;
            case "I" -> I;
            case "O" -> O;
            default -> throw new IllegalArgumentException("Invalid Block");
        };
    }
}