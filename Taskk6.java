package day1;
import java.util.Scanner;
public class Taskk6 {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter email: ");
	        String email = sc.nextLine();
	        if (email.endsWith("@company.com"))
	            System.out.println("Valid Company Email");
	        else
	            System.out.println("Invalid Company Email");
	    }
	}
