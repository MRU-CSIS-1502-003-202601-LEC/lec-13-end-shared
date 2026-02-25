package main;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileFun {

    public static void main(String[] args) throws FileNotFoundException {

        // Display the file contents to the
        // console using only the Power of Java.

        File file = new File("./res/stuffs.txt");
        Scanner fileScanner = new Scanner(file);

        // Another common way of doing this in one line:
        // Scanner fileScanner = new Scanner(new File("./res/stuffs.txt"));

        while (fileScanner.hasNextLine()) {
            String line = fileScanner.nextLine();
            System.out.println(line);
        }

        fileScanner.close();

    }

}
