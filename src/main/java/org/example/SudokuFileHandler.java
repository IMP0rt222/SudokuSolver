package org.example;

import com.google.gson.Gson;
import org.example.records.SudokuEntry;
import org.example.records.SudokuFile;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SudokuFileHandler
{
    static Gson gson = new Gson();
    static String folderPath = "src/main/resources/";
    
    public static Sudoku importFrom(String fileName) {
        return importFrom(fileName, 0);
    }
    
    public static Sudoku importFrom(String fileName, int id) {
        Optional<SudokuFile> sudoku = readSudokuFile(fileName);
        
        if (sudoku.isPresent()) {
            return sudoku
                .map((sudokuFile) -> sudokuFile.puzzles().get(id))
                .map((sudokuEntry -> new Sudoku(sudokuEntry.board())))
                .get();
        }
        return null;
    }
    
    public static List<Sudoku> importAllFrom(String fileName) {
        Optional<SudokuFile> sudoku = readSudokuFile(fileName);
        if (sudoku.isEmpty()) return null;
        
        List<Sudoku> result = new ArrayList<>();
        
        for (SudokuEntry entry : sudoku.get().puzzles()) {
            result.add(new Sudoku(entry.board()));
        }
        
        return result;
    }
    
    public static void exportTo(String fileName, Sudoku sudoku) {
        SudokuEntry entry = new SudokuEntry(0, sudoku.data);
        SudokuFile sudokuFile = new SudokuFile(List.of(entry));
        
        writeSudokuFile(fileName, sudokuFile);
    }
    
    public static void exportAllTo(String fileName, List<Sudoku> sudokus) {
        List<SudokuEntry> entries = new ArrayList<>();
        
        for (int i = 0; i < sudokus.size(); i++) {
            entries.add(new SudokuEntry(i, sudokus.get(i).data));
        }
        SudokuFile sudokuFile = new SudokuFile(entries);
        
        writeSudokuFile(fileName, sudokuFile);
    }
    
    private static Optional<SudokuFile> readSudokuFile(String fileName) {
        try (FileReader reader = new FileReader(folderPath + fileName + ".json"))
        {
            return Optional.of(gson.fromJson(reader, SudokuFile.class));
        }
        catch (IOException e) {
            System.err.println("No se pudo leer archivo .json de sudoku: " + e.getMessage());
        }
        
        return Optional.empty();
    }
    
    private static void writeSudokuFile(String fileName, SudokuFile sudokuFile) {
        try (FileWriter writer = new FileWriter(folderPath + fileName + ".json")) {
            gson.toJson(sudokuFile, writer);
        }
        catch (IOException e) {
            System.err.println("No se pudo escribir sudoku en archivo .json: " + e.getMessage());
        }
    }
}
