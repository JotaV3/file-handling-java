package model.entities;

import java.io.*;

public class FileManagement {
    private static String mainPath;

    public static String[] readFile(String pathFile){
        File path = new File(pathFile);
        mainPath = path.getParent();

        try(BufferedReader bufferedReader = new BufferedReader(new FileReader(pathFile))){
            return bufferedReader.readAllAsString().split("\n");
        }
        catch (IOException e) {
            System.out.print("Error reading the file");
        }

        return null;
    }

    public static void createNewFile(String[] items){
        new File(mainPath + "/out").mkdir();
        String outputFile = mainPath + "/out/summary.csv";

        try(BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(outputFile))){
            for(String item : items){
                bufferedWriter.write(item);
                bufferedWriter.newLine();
            }
        }
        catch (IOException e){
            System.out.print("Error writing the file");
        }
    }
}
