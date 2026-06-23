package day1;
import java.util.Scanner;
public class Taskk8 {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter mobile number: ");
	        String number = sc.nextLine();
	       StringBuffer sb = new StringBuffer(number);
	        for (int i = 0; i < 6; i++) {
	            sb.setCharAt(i, '*');
	        }
	        System.out.println(sb);
	    }
	}


