package org.example;

public class Main {
    public static void main(String[] args) {
        Sudoku sudoku = SudokuFileHandler.importFrom("sudoku");
        sudoku.solve();
        SudokuFileHandler.exportTo("sudokuResuelto", sudoku);
    }
}