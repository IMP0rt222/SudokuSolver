package org.example;

import com.google.gson.Gson;
import org.example.records.SudokuEntry;
import org.example.records.SudokuFile;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class SudokuFileHandler
{
    static Gson gson = new Gson();
    static String folderPath = "src/main/resources/";
    
    public static Sudoku importFrom(String fileName) {
        return importFrom(fileName, 0);
    }
    
    public static Sudoku importFrom(String fileName, int id) {
        try (FileReader reader = new FileReader(folderPath + fileName + ".json"))
        {
            SudokuFile json = gson.fromJson(reader, SudokuFile.class);
            SudokuEntry entry = json.puzzles().get(id);
            
            return new Sudoku(entry.board());
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static List<Sudoku> importAllFrom(String fileName) {
        try (FileReader reader = new FileReader(folderPath + fileName + ".json"))
        {
            SudokuFile json = gson.fromJson(reader, SudokuFile.class);
            List<SudokuEntry> entries = json.puzzles();
            List<Sudoku> result = new ArrayList<>();
            
            for (SudokuEntry entry : json.puzzles()) {
                result.add(new Sudoku(entry.board()));
            }
            
            return result;
        }
        catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static void exportTo(String fileName, Sudoku sudoku) {
        try (FileWriter writer = new FileWriter(folderPath + fileName + ".json"))
        {
            SudokuEntry entry = new SudokuEntry(0, sudoku.data);
            List<SudokuEntry> entries = List.of(entry);
            gson.toJson(new SudokuFile(entries), writer);
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static void exportAllTo(String fileName, List<Sudoku> sudokus) {
        try (FileWriter writer = new FileWriter(folderPath + fileName + ".json"))
        {
            List<SudokuEntry> entries = new ArrayList<>();
            
            for (int i = 0; i < sudokus.size(); i++) {
                entries.add(new SudokuEntry(i, sudokus.get(i).data));
            }
            
            gson.toJson(new SudokuFile(entries), writer);
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
