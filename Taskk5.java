package day1;

public class Taskk5 {
	    public static void main(String[] args) {

	        int departments[][] = {
	                {101,102,103},
	                {201,202},
	                {301,302,303,304}
	        };

	        int totalEmployees = 0;

	        for (int i = 0; i < departments.length; i++) {

	            System.out.println("Department " + (i + 1)
	                    + " Employee Count = "
	                    + departments[i].length);

	            totalEmployees += departments[i].length;
	        }

	        System.out.println("Total Employees = " + totalEmployees);
	    }
	}


