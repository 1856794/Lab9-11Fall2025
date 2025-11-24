import java.io.*;
import java.util.Scanner;
/**
 * tests the SalesAnalysis class. Gets file name from user checks if 
 * it exists and calls processFile and writeOutput
 *
 * @author Robert Padilla
 * @version v1.0
 * @since 11/23/25
 */
public class SalesAnalysisDemo
{
    public static void main (String args[]) throws IOException{
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Enter file name: ");
        String fileName = keyboard.nextLine();
        
        File f = new File(fileName);
        while(!f.exists()){
            System.out.print("File not found. Re-enter file name: ");
            fileName = keyboard.nextLine();
            f = new File(fileName);
            
        }
        
        SalesAnalysis test = new SalesAnalysis(fileName);
        
        test.processFile();
        test.writeOutput();
        
        
    }
}