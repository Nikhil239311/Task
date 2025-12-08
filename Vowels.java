package hi;

public class Vowels {

	public static void main(String[] args) {

		String str = "Nikhil Sutar";
        int cnt = 0;
 
        str = str.toLowerCase();
 
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
 
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                cnt++;
            }
        }
 
        System.out.println("no of vowels are : " + cnt);

	}

}
