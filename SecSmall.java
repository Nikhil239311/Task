package hi;

public class SecSmall {

	public static void main(String[] args) {
		
		int a[]= {23,56,87,78,43};
		int small=Integer.MAX_VALUE;
		int secsmall=Integer.MAX_VALUE;
		for (int num : a) {
            if (num < small) {
//            	4 < 5
            	secsmall = small;
                small = num;
            } else if (num < secsmall && num != small) {
            	secsmall = num;
            }
        }
 
        System.out.println("Second small no is : " + secsmall);
    }
	}


