package day1;
import java.util.Scanner;
public class Taskk4 {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int marks[][] = new int[3][4];
	        System.out.println("Enter marks:");
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 4; j++) {
	                marks[i][j] = sc.nextInt();
	            }
	        }
	        int highestTotal = 0;
	        int topper = 0;
	        for (int i = 0; i < 3; i++) {
	            int total = 0;
	            for (int j = 0; j < 4; j++) {
	                total += marks[i][j];
	            }
	            double average = total / 4.0;
	            System.out.println("Student " + (i + 1) + " Total = " + total);
	            System.out.println("Student " + (i + 1) + " Average = " + average);
	            if (total > highestTotal) {
	                highestTotal = total;
	                topper = i + 1;
	            }
	        }
	        System.out.println("Topper Student Number: " + topper);
	    }
	}