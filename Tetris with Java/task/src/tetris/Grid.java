package tetris;

import java.util.*;

public class Grid {
    private ArrayList<ArrayList<String>> grid;
    private Integer[][] O = {{5, 6, 9, 10}};
    private Integer[][] I = {{1, 5, 9, 13}, {4, 5, 6, 7}, {1, 5, 9, 13}, {4, 5, 6, 7}};
    private Integer[][] S = {{6, 5, 9, 8}, {5, 9, 10, 14}, {6, 5, 9, 8}, {5, 9, 10, 14}};
    private Integer[][] Z = {{4, 5, 9, 10}, {2, 5, 6, 9}, {4, 5, 9, 10}, {2, 5, 6, 9}};
    private Integer[][] L = {{1, 5, 9, 10}, {2, 4, 5, 6}, {1, 2, 6, 10}, {4, 5, 6, 8}};
    private Integer[][] J = {{2, 6, 9, 10}, {4, 5, 6, 10}, {1, 2, 5, 9}, {0, 4, 5, 6}};
    private Integer[][] T = {{1, 4, 5, 6}, {1, 4, 5, 9}, {4, 5, 6, 9}, {1, 5, 6, 9}};

    private Map<Integer, String> indexes =  new HashMap<Integer, String>();

    private Scanner sc = new Scanner(System.in);
    private boolean rotate;

    public Grid() {
        addIndexesOfBlock();
    }

    private void initializeGrid() {
        grid = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            grid.add(new ArrayList<>());
            for (int j = 0; j < 4; j++) {
                grid.get(i).add("-");
            }
        }
    }

    public void addBlock(){
        initializeGrid();
        String block = sc.nextLine();
        printGrid();
        System.out.println();
        try{
            Integer[][] chosenBlock = getBlock(block);
            for(int i = 0; i < chosenBlock.length; i++){
                grid.clear();
                initializeGrid();
                for(int j = 0; j < chosenBlock[i].length; j++){

                    setBlocks(i, j, "0", chosenBlock);
                }
                printGrid();
                System.out.println();
            }
            if(rotate){
                for(int i = 0; i < 1; i++){
                    grid.clear();
                    initializeGrid();
                    for(int j = 0; j < chosenBlock[i].length; j++){
                        setBlocks(i, j, "0", chosenBlock);
                    }
                }
                printGrid();
            }

        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    private Integer[][] getBlock(String block){
        return switch(block){
            case "T" -> {
                rotate = true;
                yield  T;
            }
            case "I" -> {
                rotate = true;
                yield I;
            }
            case "J" -> {
                rotate = true;
                yield J;
            }
            case "Z" -> {
                rotate = true;
                yield Z;
            }
            case "L" -> {
                rotate = true;
                yield  L;
            }
            case "S" -> {
                rotate = true;
                yield S;
            }
            case "O" -> O;
            default -> throw new IllegalArgumentException("Invalid block");
        };
    }

    public void printGrid(){
        for(int i = 0; i < grid.size(); i++){
            for(int j = 0; j < grid.get(i).size(); j++){
                System.out.print(grid.get(i).get(j) + " ");
            }
            System.out.println();
        }
    }

    private void addIndexesOfBlock(){
        indexes.put(0, "00");
        indexes.put(1, "01");
        indexes.put(2, "02");
        indexes.put(3, "03");

        indexes.put(4, "10");
        indexes.put(5, "11");
        indexes.put(6, "12");
        indexes.put(7, "13");

        indexes.put(8, "20");
        indexes.put(9, "21");
        indexes.put(10, "22");
        indexes.put(11, "23");

        indexes.put(12, "30");
        indexes.put(13, "31");
        indexes.put(14, "32");
        indexes.put(15, "33");
    }
    private void setBlocks(int i, int j, String block, Integer[][] chosenBlock){
        String[] position = indexes.get(chosenBlock[i][j]).split("");
        int x = Integer.parseInt(position[0]);
        int y = Integer.parseInt(position[1]);
        grid.get(x).set(y, block);
    }
}
