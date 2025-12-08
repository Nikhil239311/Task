package hi;

public class BinarySearch {

	public static void main(String[] args) {
		  int[] a = {10,20,30,40,50};
	        int t = 40;
	 
	        int low = 0, high = a.length - 1;
	        int index = 1;
	 
	        while (low <= high) {
	            int mid = (low + high) / 2;
	 
	            if (a[mid] == t) {
	                index = mid;
	                break;
	            } else if (a[mid] < t) {
	                low = mid + 1;
	            } else {
	                high = mid - 1;
	            }
	        }
	 
	        System.out.println("Index of target : " + index);
	    }
	}


