import java.io.*;
import java.util.Scanner;
/**
 * Reads an input file and returns information on that file,
 * assuming that information is sales data
 * to be used in SalesAnalysisDemo
 *
 * @author Robert Padilla
 * @version v1.0
 * @since 11/23/25
 */
public class SalesAnalysis
{
    // instance variables - replace the example below with your own
    private double[] weeklyNumber;
    private int lineNumber = 0;
    String inputFile;
    public static final int WEEKS_IN_MONTH = 4;

    /**
     * constructor that initializes weeklyNumber array, and 
     * sets inputFile to the input when creating an object
     * 
     * @param input the name of the file we are going to read
     */
    public SalesAnalysis(String input)
    {
        // initialise instance variables
        weeklyNumber = new double[WEEKS_IN_MONTH];
        inputFile = input;
    }

    /**
     * reads the file, and processes it into a String array, to
     * be turned into ints later
     *
     */
    public void processFile() throws IOException
    {
        // put your code here
        File file = new File(inputFile);
        Scanner sc = new Scanner(file);
        while (sc.hasNextLine()){
            String line = sc.nextLine();
            String[] parts = line.split(",");
            setArrayElement(parts);
        }
        sc.close();
    }
    
    /**
     * takes the values from the string array inputted, turns
     * them into ints, and totals the values. Since its called 
     * in a loop we can increment lineNumber
     * 
     * @param inArray the String array to be totaled
     */
    private void setArrayElement(String[] inArray) {
        double total = 0;
        
        for (String s: inArray){
            total += Double.parseDouble(s);
        }
        weeklyNumber[lineNumber] = total;
        lineNumber++;
    }
    
    /**
     * Calculates the min and max week for sales, the daily average
     * the total sales, and the average weekly sales. 
     * Doesn't return anything just prints
     * 
     * 
     */
    public void writeOutput(){
        double totalSales = 0;
        double min = weeklyNumber[0];
        double max = weeklyNumber[0];
        int minWeek = 1;
        int maxWeek = 1;
        
        for(int i = 0; i < WEEKS_IN_MONTH; i++){
            double weekSales = weeklyNumber[i];
            totalSales += weekSales;
            
            if(weekSales < min){
                min = weekSales;
                minWeek = i + 1;
            }
            
            if(weekSales > max){
                max = weekSales;
                maxWeek = i+1;
            }
            double dailyAvg = weekSales / 7.0;
            
            System.out.printf("Week %d: Weekly Sales = $%,.2f, Daily Avg = $%,.2f\n",
                                (i+1), weekSales, dailyAvg);
        }
        
        System.out.println();
        System.out.printf("Total Sales: $%,.2f\n", totalSales);
        System.out.printf("Average Weekly Sales; $%,.2f\n", totalSales / WEEKS_IN_MONTH);
        System.out.printf("Minimum Sales Week: Week %d: $%,.2f\n", minWeek, min);
        System.out.printf("Maximum Sales Week: Week %d: $%,.2f\n", maxWeek, max);
        
        
    }
}