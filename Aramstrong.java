package hi;

import java.util.Scanner;

public class Aramstrong {

	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter no: ");
	        int num = sc.nextInt();
	 
	        int original = num;
	        int sum = 0;
	 
	        while (num > 0) {
	            int n = num % 10;
	            sum = sum + (n * n * n);
	            num = num / 10;
	        }
	 
	        if (sum == original) {
	            System.out.println("Armstrong Number is :"+original);
	        } else {
	            System.out.println("Not Armstrong Number :"+original);
	        }
	    }
}
