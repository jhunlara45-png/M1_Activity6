//Console-based Student Grading System
import java.io.File;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintStream;
import java.util.Scanner;
public class Activity6 {
	static int xfirst;
	static int xsecond;
	static int sum;
	static int ave;
	static String xname;
	static String xstudID;
	static String xstat;
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*********************************");
		System.out.println("**** STUDENT GRADING SYSTEM  ****");
		System.out.println("*********************************");
		System.out.println("A - Add Student Information");
		System.out.println("B - Compute Student Average");
		System.out.println("C - Display Student Information");
		System.out.println("D - Exit");
		
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter choice: ");
		String choice = scan.nextLine();
	
		switch(choice)
		{
		case "A" :	
			System.out.print("Enter Student name: ");
			String sname = scan.nextLine();
			xname = sname;
			
			System.out.println("Enter Student ID: ");
			String studid = scan.nextLine();
			xstudID = studid;
			
			System.out.print("Enter number of subjects: ");
			int numsubject = scan.nextInt();
			
			
			System.out.print("Enter Grade for subject #1: ");
		    int gradesub1 = scan.nextInt();
			xfirst=gradesub1;
		    
			System.out.print("Enter Grade for subject #2: ");
			int gradesub2 = scan.nextInt();
			xsecond = gradesub2;
						
			sum = xfirst + xsecond;
			ave = sum / 2;

			System.out.println("**** Student Records Saved ****");
			System.out.println();
			System.out.println();
			System.out.println();
			
			mainMenu();
			break;
			
		case "B" :
			System.out.println("No records found. Please add Student REcord first");
			System.out.println();
			System.out.println();
			break;
			
		case "C" :
			System.out.println("Can't display, database empty. Please add Student Record first");
			System.out.println();
			System.out.println();
			break;
			
		case "D" :
			System.out.println("Exiting...");
			System.out.println();
			System.out.println();
			System.exit(0);
			break;
		}
		
	}
	
	public static void mainMenu() {
		System.out.println("*********************************");
		System.out.println("**** STUDENT GRADING SYSTEM  ****");
		System.out.println("*********************************");
		System.out.println("A - Add Student Information");
		System.out.println("B - Compute Student Average");
		System.out.println("C - Display Student Information");
		System.out.println("D - Exit");
		
		checkEntry();
		
	}
	
	public static void checkEntry() {

		Scanner scan = new Scanner(System.in);
		System.out.print("Enter choice: ");
		String choice = scan.next();
		
		switch(choice)
		{
		case "A" :	
			System.out.print("Enter Student name: ");
			String sname = scan.next();
			
			System.out.print("Enter Student ID: ");
			String sid = scan.next();
			
			System.out.print("Enter number of subjects: ");
			int numsubject = scan.nextInt();
			
			System.out.print("Enter Grade for subject #1: ");
		    int gradesub1 = scan.nextInt();
			xfirst=gradesub1;
		    
			System.out.print("Enter Grade for subject #2: ");
			int gradesub2 = scan.nextInt();
			xsecond = gradesub2;
			
			//============================================
			ave = average(xfirst,xsecond);
			System.out.println(ave);
			//============================================

			System.out.println("**** Student Records Saved ****");
			System.out.println();
			System.out.println();
			System.out.println();
			
			mainMenu();
			break;
			
		case "B" :
			System.out.println("Average: " + ave);
			if (ave > 70) {
				xstat = "";
				xstat = "PASS";
			    System.out.println("Status:  PASS");
			} else {
				xstat = "";
				xstat = "FAILED";
				System.out.println("Status:  FAILED");
			}
			System.out.println();
			System.out.println();
			mainMenu();
			break;
		case "C" :
			System.out.println();
			System.out.println();
			System.out.println();
			System.out.println("-------- STUDENT SUMMARY -------");
			System.out.println("Student Name: " + xname);
			System.out.println("Student ID: " + xstudID);
			System.out.println("Average Grade: " + ave);
			System.out.println("Status: " + xstat);
			System.out.println("--------------------------------");
			System.out.println();
			System.out.println();
			mainMenu();
			break;
			
		case "D" :
			System.out.println("Exiting...");
			System.out.println();
			System.out.println();
			System.exit(0);
			break;
		}
		
	}
	public static int average(int a, int b) {
		int c = a + b;
		int d = c / 2;
		return d;
	}	

}
