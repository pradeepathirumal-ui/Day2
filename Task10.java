package day1;

public class Task10 {
	
	public static void main(String[]args) {
		
		int a=10;
		int b=20;
		int temp;
		
		System.out.println("Original Values:");
		
		System.out.println("A="+a);
		System.out.println("B="+b);
		
		temp=a;
		a=b;
		b=temp;
		
		System.out.println("Swapped Values:");
		
		System.out.println("A="+a);
		System.out.println("B="+b);
	}

}
