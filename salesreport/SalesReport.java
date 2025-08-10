package salesreport;
import javax.swing.JOptionPane;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;


public class SalesReport 
{
	public static void main(String[] args) throws IOException
	{
		String filename=getFilename();
		double total=getTotalSales(filename);
		double average=total/30;
		displayResult(total,average);
		System.exit(0);
	}
	public static String getFilename() 
	{
		return JOptionPane.showInputDialog("Name of the file:");
	}
	public static double getTotalSales(String filename) throws IOException
	{
		File file=new File(filename);
		Scanner inputFile=new Scanner(file);
		double total=0.0;
		
		while (inputFile.hasNext()) 
		{
			double sales=inputFile.nextDouble();
			total+=sales;
		}
		inputFile.close();
		return total;
	}
	public static void displayResult(double total, double average) 
	{
		String message=String.format("Total: "+ total +" Average: "+average);
		JOptionPane.showMessageDialog(null, message);
	}
}
