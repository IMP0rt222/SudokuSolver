package org.example;

import java.io.File;

public class Sudoku
{
    final static int BOARD_SIZE = 9;
    final static int BOX_SIZE = 3;
    int[][] data;
    
    public Sudoku(int[][] data) {
        this.data = data;
    }
    
    public static void fromFile(File path) {
        //TODO implement fromFile method
    }
    
    public boolean isNumberInRow(int number, int row) {
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (data[row][i] == number) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isNumberInCol(int number, int col) {
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (data[i][col] == number) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isNumberInBox(int number, int row, int col) {
        int startX = col / BOX_SIZE * BOX_SIZE;
        int startY = row / BOX_SIZE * BOX_SIZE;
        int endX = startX + BOX_SIZE;
        int endY = startY + BOX_SIZE;
        
        for (int i = startY; i < endY; i++) {
            for (int j = startX; j < endX; j++) {
                if (data[i][j] == number) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean solve() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (data[i][j] != 0) continue;
                
                for (int k = 1; k <= 9; k++) {
                    if (!isNumberInBox(k, i, j) && !isNumberInCol(k, j) && !isNumberInRow(k, i)) {
                        data[i][j] = k;
                        
                        if (solve()) {
                            return true;
                        }
                        else {
                            data[i][j] = 0;
                        }
                    }
                }
                
                return false;
            }
        }
        
        return true;
    }
    
    @Override public String toString() {
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (i % BOX_SIZE == 0 && i != 0) {
                sb.append("---------+-----------+---------\n");
            }
            
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (j % BOX_SIZE == 0 && j != 0) {
                    sb.append("|  ");
                }
                if (data[i][j] == 0) {
                    sb.append(".  ");
                }
                else {
                    sb.append(data[i][j]).append("  ");
                }
            }
            
            sb.append("\n");
        }
        
        return sb.toString();
    }
}
