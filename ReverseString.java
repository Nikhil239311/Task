package hi;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
//		String s="Nikhil";
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string ");
		String c=sc.next();
		String rev="";
		
		for(int i=c.length()-1;i>=0;i--) {
			rev+=c.charAt(i);
		}
		System.out.println("Reverse string is :"+rev);

	}

}
