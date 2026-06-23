package day1;

import java.util.Scanner;

public class Task8 {
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		int total;
		double average;
		double percentage;
		
		System.out.println("Enter 5 subject marks");
		
		int m1=sc.nextInt();
		int m2=sc.nextInt();
		int m3=sc.nextInt();
		int m4=sc.nextInt();
		int m5=sc.nextInt();
		
		total=m1+m2+m3+m4+m5;
		average=total/5;
		percentage=average;
		
		System.out.println("Total:"+total);
		System.out.println("average:"+average);
		System.out.println("Percentage:"+percentage);
	}

}
