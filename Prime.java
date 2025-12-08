package hi;

import java.util.Scanner;

public class Prime {

	public static void main(String args[]) {
		System.out.println("HIII");
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter a interger ");
		
		int n=sc.nextInt();
		
		int cnt=0;
		
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				cnt++;
			}
		}
		if(cnt==2) {
			System.out.println("THe given no is prime "+n);
		}else {
			System.out.println("The given no is not prime "+n);
		}
	}
}
